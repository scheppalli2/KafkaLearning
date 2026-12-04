package com.example.one;

import java.util.Map;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:8765", allowedHeaders = "*")
public class ValueController {
  static final String FLOW_HEADER = "X-Flow";

  private final RestClient serviceTwo = RestClient.create();

  @PostMapping("/value")
  public Map<String, String> value(
      @RequestHeader(value = FLOW_HEADER, required = false) String flow,
      @RequestBody Map<String, String> body) {
    String text = body.getOrDefault("text", "");
    String forwarded = appendHop(flow, "service-one");
    ServiceTwoReply reply =
        serviceTwo
            .post()
            .uri("http://127.0.0.1:8082/message")
            .header(FLOW_HEADER, forwarded)
            .contentType(MediaType.APPLICATION_JSON)
            .body(Map.of("value", text))
            .retrieve()
            .body(ServiceTwoReply.class);
    String message = reply == null ? "" : reply.message();
    String seen = reply == null ? forwarded : reply.flow();
    return Map.of("value", text, "message", message, "flow", seen);
  }

  private static String appendHop(String flow, String hop) {
    if (flow == null || flow.isBlank()) {
      return hop;
    }
    return flow + "," + hop;
  }

  private record ServiceTwoReply(String message, String flow) {}
}
