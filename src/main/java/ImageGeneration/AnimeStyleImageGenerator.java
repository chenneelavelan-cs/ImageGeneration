package ImageGeneration;

import ImageGeneration.Adapters.ImageGenerationAPI;

public class AnimeStyleImageGenerator extends ImageGenerator {
    
    public AnimeStyleImageGenerator(ImageGenerationAPI apiAdapter) {
        super(apiAdapter);
    }

    @Override
    protected String preparePrompt(String prompt) {
        return "You are an expert anime artist. Create an anime-style image based on the following description: " + prompt;
    }

    @Override
    protected byte[] postProcessImage(byte[] imageData) {
        System.out.println("Post-processing the anime-style image data.");
        return imageData; // Placeholder, no actual processing
    }
}