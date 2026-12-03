import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Scanner;
import javax.imageio.ImageIO;

public class Steganography {

    // Hide message inside image
    static void hideMessage(String input, String output, String message)
            throws Exception {

        BufferedImage image = ImageIO.read(new File(input));

        if (image == null) {
            throw new Exception("Invalid image file!");
        }

        message = message + "#END#";
        byte[] data = message.getBytes();

        int index = 0;

        for (int y = 0; y < image.getHeight() && index < data.length * 8; y++) {

            for (int x = 0; x < image.getWidth() && index < data.length * 8; x++) {

                int pixel = image.getRGB(x, y);

                int r = (pixel >> 16) & 255;
                int g = (pixel >> 8) & 255;
                int b = pixel & 255;

                int bit = (data[index / 8] >> (7 - index % 8)) & 1;

                r = (r & 254) | bit;

                int newPixel =
                        (255 << 24) |
                        (r << 16) |
                        (g << 8) |
                        b;

                image.setRGB(x, y, newPixel);

                index++;
            }
        }

        if (index < data.length * 8) {
            throw new Exception("Image is too small for this message!");
        }

        ImageIO.write(image, "png", new File(output));

        System.out.println("Message hidden successfully!");
    }

    // Extract message
    static String extractMessage(String file) throws Exception {

        BufferedImage image = ImageIO.read(new File(file));

        if (image == null) {
            throw new Exception("Invalid image file!");
        }

        StringBuilder message = new StringBuilder();

        int value = 0;
        int count = 0;

        for (int y = 0; y < image.getHeight(); y++) {

            for (int x = 0; x < image.getWidth(); x++) {

                int pixel = image.getRGB(x, y);

                int r = (pixel >> 16) & 255;

                int bit = r & 1;

                value = (value << 1) | bit;
                count++;

                if (count == 8) {

                    message.append((char) value);

                    if (message.toString().endsWith("#END#")) {

                        return message.substring(
                                0,
                                message.length() - 5
                        );
                    }

                    value = 0;
                    count = 0;
                }
            }
        }

        return message.toString();
    }

    public static void main(String[] args) {

        try {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter image path: ");
            String input = sc.nextLine();

            File imageFile = new File(input);

            if (!imageFile.exists()) {
                System.out.println("ERROR: Image file not found!");
                System.out.println("You entered: " + input);
                System.out.println("Java searched at:");
                System.out.println(imageFile.getAbsolutePath());
                return;
            }

            System.out.print("Enter secret message: ");
            String secret = sc.nextLine();

            String output = "stego.png";

            // Hide message
            hideMessage(input, output, secret);

            // Extract message
            String result = extractMessage(output);

            System.out.println();
            System.out.println("Original Message  : " + secret);
            System.out.println("Extracted Message : " + result);
            System.out.println("Stego image       : " + new File(output).getAbsolutePath());

            sc.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}