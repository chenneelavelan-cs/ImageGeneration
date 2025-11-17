package ImageGeneration.Adapters;

import com.fasterxml.jackson.databind.JsonNode;

/**
 * Abstract base class for image generation API adapters.
 * Defines the method to generate images from prompts.
 */
public abstract class ImageGenerationAPI {

    public byte[] generateImage(String prompt) {
        JsonNode response = generateImageFromPrompt(prompt);

        if (response == null) {
            throw new RuntimeException("Image API returned null response!");
        }

        String base64Data = null;
        
        // Handle different response formats from different APIs
        if (response.has("base64Image")) {
            // Gemini format
            base64Data = response.get("base64Image").asText();
        }
        
        if (base64Data == null || base64Data.isEmpty()) {
            throw new RuntimeException("Invalid API response: missing base64 image data");
        }

        return java.util.Base64.getDecoder().decode(base64Data);
    }

    protected abstract JsonNode generateImageFromPrompt(String prompt);
}
