import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class zad13 {
    public static void loadConfiguration(String path) throws ConfigurationException {

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            System.out.println(reader.readLine());

        } catch (IOException e) {

            throw new ConfigurationException("Nie udalo sie wczytac configu: " + path, e);

        }
    }

    public static void main(String[] args) {

        try {
            loadConfiguration("configuracja.txt");
        } catch (ConfigurationException e) {
            System.out.println(e.getMessage());
            System.out.println("Z powodu: " + e.getCause());
        }
    }
}

class ConfigurationException extends Exception {
    public ConfigurationException(String message) {
        super(message);
    }

    public ConfigurationException(String message, Throwable cause) {
        super(message, cause);
    }
}
