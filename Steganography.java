import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Steganography {

    public static BufferedImage loadImage(String path) throws IOException {
        return ImageIO.read(new File(path));
    }

    public static void saveImage(BufferedImage image, String path) throws IOException {
    ImageIO.write(image, "png", new File(path));
    }


    public static String messageToBinary(String message) {
        StringBuilder binary = new StringBuilder();
        for (char c : message.toCharArray()) {
            String binString = String.format("%8s", Integer.toBinaryString(c)).replace(' ', '0');
            binary.append(binString);
        }
        return binary.toString();
    }

    public static BufferedImage hideMessage(BufferedImage image, String message) {
        String messageBinary = messageToBinary(message) + "00000000"; // delimiter
        int msgIndex = 0;
        int msgLength = messageBinary.length();

        outerLoop:
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int rgb = image.getRGB(x, y);

                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;

                if (msgIndex < msgLength) {
                    r = (r & 0xFE) | (messageBinary.charAt(msgIndex) - '0');
                    msgIndex++;
                }
                if (msgIndex < msgLength) {
                    g = (g & 0xFE) | (messageBinary.charAt(msgIndex) - '0');
                    msgIndex++;
                }
                if (msgIndex < msgLength) {
                    b = (b & 0xFE) | (messageBinary.charAt(msgIndex) - '0');
                    msgIndex++;
                }

                int newRgb = (r << 16) | (g << 8) | b;
                image.setRGB(x, y, newRgb);

                if (msgIndex >= msgLength) {
                    break outerLoop;
                }
            }
        }
        return image;
    }

    public static String extractMessage(BufferedImage image) {
        StringBuilder binary = new StringBuilder();

        outerLoop:
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int rgb = image.getRGB(x, y);

                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;

                binary.append(r & 1);
                binary.append(g & 1);
                binary.append(b & 1);

                if (binary.length() >= 8) {
                    String lastByte = binary.substring(binary.length() - 8);
                    if (lastByte.equals("00000000")) { // delimiter
                        break outerLoop;
                    }
                }
            }
        }

        StringBuilder message = new StringBuilder();
        for (int i = 0; i + 8 <= binary.length(); i += 8) {
            String byteString = binary.substring(i, i + 8);
            if (byteString.equals("00000000")) break;
            int charCode = Integer.parseInt(byteString, 2);
            message.append((char) charCode);
        }
        return message.toString();
    }
}
