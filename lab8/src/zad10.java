import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class zad10 {

    public static void printFile(String path) throws IOException {

        BufferedReader reader = null;
        try {

            reader = new BufferedReader(new FileReader(path));
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } finally {
            if (reader != null) {
                reader.close();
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
