import java.io.*;
import java.awt.Color;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class Main {
    public static void main(String[] args) throws IOException {

        File folder = new File("images");
        File[] files = folder.listFiles();

        PrintWriter out = new PrintWriter("features.csv");
        out.println("Image,Red,Green,Blue");

        for (File file : files) {

            BufferedImage img = ImageIO.read(file);

            if (img == null) {
                continue;
            }

            long red = 0;
            long green = 0;
            long blue = 0;

            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {

                    Color c = new Color(img.getRGB(x, y));

                    red = red + c.getRed();
                    green = green + c.getGreen();
                    blue = blue + c.getBlue();
                }
            }

            int total = img.getWidth() * img.getHeight();

            red = red / total;
            green = green / total;
            blue = blue / total;

            out.println(file.getName() + "," + red + "," + green + "," + blue);
        }

        out.close();
        System.out.println("Done!");
    }
}
