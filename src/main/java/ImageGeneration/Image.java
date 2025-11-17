package ImageGeneration;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Image {

    private byte[] imageData;

    public Image(byte[] imageData) {
        this.imageData = imageData;
        System.out.println("Image object created.");
    }

    public void saveToFile(String fileName, String path) {
        System.out.println("Saving image to path: " + path);

        // ensure directory exists
        File directory = new File(path);
        if (!directory.exists()) {
            directory.mkdirs(); // create folder if missing
        }

        File file = new File(directory, fileName);

        try (FileOutputStream fos = new FileOutputStream(file)) {
            fos.write(imageData);
            System.out.println("Image saved successfully at: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Failed to save image: " + e.getMessage());
        }
    }
}
