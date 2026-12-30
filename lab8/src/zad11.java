import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class zad11 {

    public static void printFile(String path) throws IOException {

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        }
    }

    public static void main(String[] args) {

        try {

            printFile("data.txt");
            printFile("nie_ma.txt");

        } catch (IOException e) {
            System.out.println("Blad pliku: " + e.getMessage());
        }
    }
}
