package ImageGeneration;

import ImageGeneration.Adapters.ImageGenerationAPI;

public class NormalImageGeneration extends ImageGenerator {

    public NormalImageGeneration(ImageGenerationAPI apiAdapter) {
        super(apiAdapter);
    }
    
    @Override
    protected String preparePrompt(String prompt) {
        return "You are an expert artist. Create a high-quality image, More Humanistic based on the following description: " + prompt;
    }

    @Override
    protected byte[] postProcessImage(byte[] imageData) {
        System.out.println("Post-processing the image data.");
        return imageData; // Placeholder, no actual processing
    }
}
