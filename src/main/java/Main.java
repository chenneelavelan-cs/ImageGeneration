import java.util.Scanner;

import ImageGeneration.AnimeStyleImageGenerator;
import ImageGeneration.Environment;
import ImageGeneration.Image;
import ImageGeneration.ImageGenerator;
import ImageGeneration.NormalImageGeneration;
import ImageGeneration.Adapters.ChatGPTImageAPIAdapter;
import ImageGeneration.Adapters.ImageGenerationAPI;
import ImageGeneration.Adapters.PollinationsImageAPIAdapter;

public class Main {
    public static void main(String[] args) {
        System.out.println("Image Generation Using Template and Adapter Design Patterns!");


        // plan
        // will create an abstract class called ImageGenerator with 
        // a template method generateImage() and
        // abstract methods like preparePrompt(), callAPI(), postProcessImage(), beforeImageSave()
        // concrete subclasses like NormalImageGenerator, AnimeStyleImageGenerator will implement the specific steps
        // Adpater pattern to integrate different image generation APIs like ChatGPTs and Gemini's APIs

        // plan to using adapter pattern to integrate different image generation APIs
        // create an interface ImageGenerationAPI with method generateImageFromPrompt(String prompt)
        // create adapter classes like ChatGPTImageAPIAdapter, GeminiImageAPIAdapter implementing ImageGenerationAPI
        // these adapters will internally call the respective APIs to generate images
        // the ImageGenerator subclasses will use these adapters to generate images without worrying about API specifics

        // ImageGenerator generator = new NormalImageGeneration();
        // generator.generateImage();

        // using Gemini API adapter
        // ImageGenerator generator = new GeminiStyleImageGeneration();

        // but we are not using adapter pattern here
        // how to use adapter pattern here
        // we can pass the adapter as a dependency to the ImageGenerator

        // example
        // ImageGenerationAPI apiAdapter = new GeminiImageAPIAdapter();
        // ImageGenerator generator = new NormalImageGeneration(apiAdapter);
        // generator.generateImage();

        // ChatAPIAdapter is PAID API - commented out due to billing limits
        // ImageGenerationAPI chatGPTApiAdapter = new ChatGPTImageAPIAdapter(Environment.OPENAI_API_KEY);

        // String basePrompt = "Cricket Match";
        // ImageGenerationAPI pollinationsAdapter = new PollinationsImageAPIAdapter(); // FREE API - No key needed!
        
        // ImageGenerator generator = new NormalImageGeneration(pollinationsAdapter);
        // Image generatedImage = generator.generateImage(basePrompt);
        // generatedImage.saveToFile("generated_image_pollinations_1.png", "Output/");

        // generator = new AnimeStyleImageGenerator(pollinationsAdapter);
        // Image generatedAnimeImage = generator.generateImage(basePrompt);
        // generatedAnimeImage.saveToFile("generated_anime_image_pollinations_1.png", "Output/");

        // here i have used adapter pattern for easy switching between different image generation APIs.
        // i have used template pattern for defining the steps of image generation process which different styles can implement.

        Scanner scanner = new Scanner(System.in);
        String userPrompt;
        String fileName;
        
        while (true) {

            System.out.print("Enter the base prompt for image generation: ");
            userPrompt = scanner.nextLine();

            // check for propmpt validity
            if (userPrompt.trim().isEmpty()) {
                System.out.println("Prompt cannot be empty. Please enter a valid prompt.");
                continue;
            }

            System.out.print("Enter the filename to save the image (with .png extension): ");
            fileName = scanner.nextLine();
            
            if (fileName.trim().isEmpty() || !fileName.endsWith(".png")) {
                System.out.println("Invalid filename. Please provide a valid .png filename.");
                continue;
            }

            scanner.close();
            break;
        }

        System.out.println("\nGenerating image with prompt: " + userPrompt + " and saving as: " + fileName);
        ImageGenerationAPI pollinationsAdapter = new PollinationsImageAPIAdapter(); // FREE API - No key needed!
        ImageGenerator generator = new NormalImageGeneration(pollinationsAdapter);
        Image generatedImage = generator.generateImage(userPrompt);
        generatedImage.saveToFile(fileName, "Output/");

        System.out.println("\n Generating Image in anime Style as well...");
        generator = new AnimeStyleImageGenerator(pollinationsAdapter);
        Image generatedAnimeImage = generator.generateImage(userPrompt);
        String animeFileName = "anime_" + fileName;
        generatedAnimeImage.saveToFile(animeFileName, "Output/");

        System.out.println("\n Images generated and saved successfully! ");
    }
}