public class zad14 {

    // 1. nie jest potrzebne bo Integer.parseInt rzuca uncheck NumberFormatException
    // 2. catch Exception jest za nie doprecyzowany
    // 3. zwracanie 0 gubi info, że był bląd
    // 4. nie da sie wtedy odrożnic 0 od error "abc"

    public static int readNumber(String text) {
        if (text == null || text.isBlank()) {

            throw new IllegalArgumentException("Pusty tekst");
        }
        return Integer.parseInt(text);
    }

    public static void main(String[] args) {

        System.out.println(readNumber("0"));

        try {

            System.out.println(readNumber("abc"));

        } catch (NumberFormatException e) {

            System.out.println("Niepoprawna liczba: " + e.getMessage());
        }
    }
}
