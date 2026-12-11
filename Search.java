import java.io.*;
import java.util.*;

public class Search {
    public static void main(String[] args) throws IOException {

        Scanner input = new Scanner(System.in);
        Scanner file = new Scanner(new File("features.csv"));

        String[] names = new String[20];
        int[] red = new int[20];
        int[] green = new int[20];
        int[] blue = new int[20];
        double[] distance = new double[20];

        file.nextLine();

        int count = 0;

        while (file.hasNextLine()) {
            String[] data = file.nextLine().split(",");

            names[count] = data[0];
            red[count] = Integer.parseInt(data[1]);
            green[count] = Integer.parseInt(data[2]);
            blue[count] = Integer.parseInt(data[3]);

            count++;
        }

        file.close();

        System.out.println("Enter an image name:");
        String name = input.nextLine();

        int index = -1;

        for (int i = 0; i < count; i++) {
            if (names[i].equals(name)) {
                index = i;
            }
        }

        if (index == -1) {
            System.out.println("Image not found");
            return;
        }

        for (int i = 0; i < count; i++) {
            int r = red[i] - red[index];
            int g = green[i] - green[index];
            int b = blue[i] - blue[index];

            distance[i] = Math.sqrt(r*r + g*g + b*b);
        }

        distance[index] = Double.MAX_VALUE;

        System.out.println("Most similar images:");

        for (int i = 0; i < 5; i++) {
            int best = 0;

            for (int j = 0; j < count; j++) {
                if (distance[j] < distance[best]) {
                    best = j;
                }
            }

            System.out.println((i + 1) + ". " + names[best]
                + " Distance: " + distance[best]);

            distance[best] = Double.MAX_VALUE;
        }
    }
}
