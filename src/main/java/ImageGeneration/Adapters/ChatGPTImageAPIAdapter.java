package ImageGeneration.Adapters;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class ChatGPTImageAPIAdapter extends ImageGenerationAPI {

    private final String apiKey;
    private final HttpClient httpClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public ChatGPTImageAPIAdapter(String apiKey) {
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newHttpClient();
    }

    @Override
    protected JsonNode generateImageFromPrompt(String prompt) {

        System.out.println("Generating image using ChatGPT API with prompt: " + prompt);

        try {

            String requestBody = """
            {
                "model": "dall-e-3",
                "prompt": "%s",
                "size": "1024x1024",
                "response_format": "b64_json"
            }
            """.formatted(prompt.replace("\"", "\\\""));

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.openai.com/v1/images/generations"))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + apiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                System.err.println("Error from API: " + response.body());
                throw new RuntimeException("ChatGPT API error: " + response.body());
            }

            // Parse JSON and convert to consistent format
            JsonNode jsonResponse = mapper.readTree(response.body());
            ObjectNode root = mapper.createObjectNode();
            String base64Data = jsonResponse.get("data").get(0).get("b64_json").asText();
            root.put("base64Image", base64Data);
            
            return root;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to generate image from ChatGPT API", e);
        }
    }
}
