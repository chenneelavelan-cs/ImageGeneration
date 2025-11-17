package ImageGeneration;

import ImageGeneration.Adapters.ImageGenerationAPI;

/**
 * Abstract base class for image generators.
 * Defines the template method and abstract steps for image generation.
 * Uses the Template Method design pattern.
 * Step 1: preparePrompt() - Abstract method to prepare the prompt for the API.
 * Step 2: callAPI() - Concrete method to call the image generation API using the adapter.
 * Step 3: postProcessImage() - Abstract method for any post-processing on the generated image.
 */
public abstract class ImageGenerator {

    ImageGenerationAPI apiAdapter;

    public ImageGenerator(ImageGenerationAPI apiAdapter) {
        this.apiAdapter = apiAdapter;
    }
    
    public final Image generateImage(String prompt) {
        String preparedPrompt = preparePrompt(prompt);
        byte[] imageData = callAPI(preparedPrompt);
        byte[] processedImage = postProcessImage(imageData);
        System.out.println("Image generated successfully.");
        System.out.println("Image: " + processedImage);
        return new Image(processedImage);
    }

    protected abstract String preparePrompt(String prompt);
    protected byte[] callAPI(String prompt) {
        System.out.println("Calling API with prompt: " + prompt);
        return apiAdapter.generateImage(prompt);
    }
    protected abstract byte[] postProcessImage(byte[] imageData);
}