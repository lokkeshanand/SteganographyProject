import java.awt.image.BufferedImage;
import java.io.IOException;
import java.sql.Connection;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SteganographyDAO dao = new SteganographyDAO(); // create DAO object

            Connection testConn = DBConnection.getConnection();
        if(testConn == null){
        System.out.println("❌ Connection is null! Cannot proceed.");
        } else {
        System.out.println("✅ Connection OK!");
        }


        try {
            // ---- Step 1: Get Original Image ----
            System.out.println("Enter path of image to use for hiding message:");
            String coverImagePath = scanner.nextLine();
            BufferedImage coverImage = Steganography.loadImage(coverImagePath);

            // ---- Step 2: Get Message ----
            System.out.println("Enter message to hide:");
            String secretMessage = scanner.nextLine();

            // ---- Step 3: Hide Message using LSB ----
            BufferedImage steganoImage = Steganography.hideMessage(coverImage, secretMessage);

            // ---- Step 4: Save New Image ----
            System.out.println("Enter path to save steganographed image (use .png):");
            String outputPath = scanner.nextLine();
            Steganography.saveImage(steganoImage, outputPath);

            System.out.println("✅ Message hidden and image saved successfully!");

            // ---- Step 5: Insert paths into Database ----
            String convertedName = extractFileName(outputPath); // Get file name from path
            dao.insertImageRecord(coverImagePath, outputPath, convertedName);

            // ---- Step 6: Extraction Demo ----
            System.out.println("\nExtracting message from saved image...");
            BufferedImage inputImage = Steganography.loadImage(outputPath);
            String extractedMessage = Steganography.extractMessage(inputImage);
            System.out.println("🕵️ Extracted message: " + extractedMessage);

        } catch (IOException e) {
            System.err.println("❌ Error loading or saving image: " + e.getMessage());
            e.printStackTrace();
        }

        scanner.close();
    }

    // Utility function to extract filename from full path
    private static String extractFileName(String filePath) {
        return filePath.substring(filePath.lastIndexOf("\\") + 1); // for Windows paths
        // For Linux/Mac users, replace "\\" with "/"
    }
}
