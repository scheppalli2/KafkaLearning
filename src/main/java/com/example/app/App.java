package com.example.app;

public final class App {
  public static String greet(String name) {
    if (name == null || name.isBlank()) {
      return "Hello, world!";
    }
    return "Hello, " + name + "!";
  }

  public static void main(String[] args) {
    String name = args.length > 0 ? args[0] : "world";
    System.out.println(greet(name));
  }
}
