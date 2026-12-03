package com.example.app;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Serves the Vue page and the singleton endpoints at http://BacktoJava2027. */
public final class WebServer {
  private static final String HOST = "BacktoJava2027";
  private static final int PORT = 80;

  public static void main(String[] args) throws IOException {
    HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", PORT), 0);
    server.createContext("/", WebServer::handle);
    server.start();
    System.out.println("http://" + HOST);
  }

  private static void handle(HttpExchange exchange) throws IOException {
    String path = exchange.getRequestURI().getPath();
    String method = exchange.getRequestMethod();
    drain(exchange.getRequestBody());

    if ("/api/singleton".equals(path) && "GET".equals(method)) {
      writeJson(exchange, Singleton.getInstance().getId());
      return;
    }
    if ("/api/singleton/refresh".equals(path) && "POST".equals(method)) {
      writeJson(exchange, Singleton.refresh().getId());
      return;
    }
    if (("/".equals(path) || "/index.html".equals(path)) && "GET".equals(method)) {
      writeFile(exchange, Path.of("web", "index.html"), "text/html; charset=UTF-8");
      return;
    }
    if ("/styles.css".equals(path) && "GET".equals(method)) {
      writeFile(exchange, Path.of("web", "styles.css"), "text/css; charset=UTF-8");
      return;
    }

    exchange.sendResponseHeaders(404, -1);
    exchange.close();
  }

  private static void writeJson(HttpExchange exchange, String id) throws IOException {
    byte[] body = ("{\"id\":\"" + id + "\"}").getBytes(StandardCharsets.UTF_8);
    exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
    exchange.sendResponseHeaders(200, body.length);
    exchange.getResponseBody().write(body);
    exchange.close();
  }

  private static void writeFile(HttpExchange exchange, Path file, String contentType)
      throws IOException {
    if (!Files.isRegularFile(file)) {
      byte[] missing = (file + " was not found.").getBytes(StandardCharsets.UTF_8);
      exchange.sendResponseHeaders(404, missing.length);
      exchange.getResponseBody().write(missing);
      exchange.close();
      return;
    }
    byte[] body = Files.readAllBytes(file);
    exchange.getResponseHeaders().set("Content-Type", contentType);
    exchange.sendResponseHeaders(200, body.length);
    exchange.getResponseBody().write(body);
    exchange.close();
  }

  private static void drain(InputStream input) throws IOException {
    input.readAllBytes();
    input.close();
  }
}
