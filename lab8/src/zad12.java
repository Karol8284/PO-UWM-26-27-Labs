public class zad12 {

    public static void main(String[] args) {
         try (DatabaseConnection conn = new DatabaseConnection()) {

            conn.query();

         }


    }
}

class DatabaseConnection implements AutoCloseable {

    public DatabaseConnection() {
        System.out.println("Połączenie otwarte.");
    }

    public void query() {
        System.out.println("Wykonuję zapytanie.");
    }

    @Override
    public void close() {
        System.out.println("Połączenie zamknięte.");
    }
}
