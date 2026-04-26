package app.AI_Backend.llm;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
// =========================
// LLM CALL
// =========================
public class LLMClient {

    public String callLLM(String prompt) {
        try {
            Map<String, Object> json = Map.of(
                    "model", "llama3.2:3b",
                    "prompt", prompt,
                    "stream", false,
                    "options", Map.of(
                            "num_predict", 1000,
                            "temperature", 0.2
                    )
            );

            String body = new ObjectMapper().writeValueAsString(json);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:11434/api/generate"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();

            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            JsonNode node = new ObjectMapper().readTree(response.body());

            return node.get("response").asText();

        } catch (Exception e) {
            throw new RuntimeException("LLM call failed", e);
        }
    }
}
