package ImageGeneration.Adapters;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class PollinationsImageAPIAdapter extends ImageGenerationAPI {

    private final HttpClient httpClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public PollinationsImageAPIAdapter() {
        this.httpClient = HttpClient.newHttpClient();
    }

    @Override
    protected JsonNode generateImageFromPrompt(String prompt) {
        System.out.println("Generating image using Pollinations API (FREE) with prompt: " + prompt);

        try {
            // Pollinations API is completely free and doesn't require API keys
            // URL format: https://image.pollinations.ai/prompt/{prompt}?width=1024&height=1024&nologo=true
            String encodedPrompt = URLEncoder.encode(prompt, StandardCharsets.UTF_8);
            String imageUrl = String.format(
                "https://image.pollinations.ai/prompt/%s?width=4096&height=4096&nologo=true&enhance=true", 
                encodedPrompt
            );

            System.out.println("Requesting image from: " + imageUrl);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(imageUrl))
                    .header("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36")
                    .GET()
                    .build();

            HttpResponse<byte[]> response = httpClient.send(request, HttpResponse.BodyHandlers.ofByteArray());

            System.out.println("Pollinations API Response Status: " + response.statusCode());
            System.out.println("Response Content-Type: " + response.headers().firstValue("Content-Type").orElse("unknown"));
            System.out.println("Image size: " + response.body().length + " bytes");

            if (response.statusCode() != 200) {
                throw new RuntimeException("Pollinations API error: HTTP " + response.statusCode());
            }

            // Check if we actually got an image
            String contentType = response.headers().firstValue("Content-Type").orElse("");
            if (!contentType.startsWith("image/")) {
                throw new RuntimeException("Pollinations API error: Expected image but got " + contentType);
            }

            // Convert image bytes to base64
            byte[] imageBytes = response.body();
            String base64Image = Base64.getEncoder().encodeToString(imageBytes);

            System.out.println("Successfully generated image with " + imageBytes.length + " bytes");
            System.out.println("Base64 length: " + base64Image.length() + " characters");

            // Create response in expected format
            ObjectNode root = mapper.createObjectNode();
            root.put("base64Image", base64Image);
            
            return root;

        } catch (Exception e) {
            System.err.println("Exception in Pollinations adapter: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to generate image from Pollinations API: " + e.getMessage(), e);
        }
    }
}