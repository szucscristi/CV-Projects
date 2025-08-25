
package com.pixelarchive.webservice.controller;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AIController {

    private static final String DEEPSEEK_API_URL = "https://openrouter.ai/api/v1/chat/completions";
    private static final String API_KEY           = "HIDDEN !";

    @PostMapping("/ask")
    public ResponseEntity<JsonNode> askAI(@RequestBody JsonNode request) {
        String userMessage = request.path("message").asText("");

        JsonNode payload = com.fasterxml.jackson.databind.node.JsonNodeFactory.instance
                .objectNode()
                .put("model", "deepseek/deepseek-chat:free")
                .set("messages", com.fasterxml.jackson.databind.node.JsonNodeFactory.instance
                        .arrayNode()
                        .add(
                                com.fasterxml.jackson.databind.node.JsonNodeFactory.instance
                                        .objectNode()
                                        .put("role", "user")
                                        .put("content", userMessage)
                        )
                );

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(API_KEY);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<JsonNode> entity = new HttpEntity<>(payload, headers);
        RestTemplate rest = new RestTemplate();

        ResponseEntity<JsonNode> resp = rest.exchange(
                DEEPSEEK_API_URL,
                HttpMethod.POST,
                entity,
                JsonNode.class
        );

        return ResponseEntity
                .status(resp.getStatusCode())
                .body(resp.getBody());
    }
}
