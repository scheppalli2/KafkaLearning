package com.example.two;

import java.util.Map;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:8765", allowedHeaders = "*")
public class MessageController {
  static final String FLOW_HEADER = "X-Flow";

  @PostMapping("/message")
  public Map<String, String> message(
      @RequestHeader(value = FLOW_HEADER, required = false) String flow,
      @RequestBody Map<String, String> body) {
    String value = body.getOrDefault("value", "");
    String received = flow == null ? "" : flow;
    return Map.of("message", value + " how are you doing", "flow", received);
  }
}
