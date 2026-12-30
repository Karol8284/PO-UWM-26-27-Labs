Wsystko ze starego REAMMY.md już chyba nie aktualne, bo zmeniam styl pisania 

## Coś w tym stylu
``` code:
public class zad14 {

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

```

###zdaje mi się to czytelniejsze niż 
<img width="236" height="762" alt="image" src="https://github.com/user-attachments/assets/f431861b-e18e-4f6e-b3e3-80561f302c67" />

nie chcę mi się przepisywać poprzednie labs oczywiście 
