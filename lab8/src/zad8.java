public class zad8 {

    public static void methodC() {
        throw new DataProcessingException("Error w C");
    }

    public static void methodB() {
        methodC();

    }

    public static void methodA() {
        try {
            methodB();
        } catch (DataProcessingException e) {
            System.out.println("chatch w A: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        methodA();
    }
}

class DataProcessingException extends RuntimeException {
    public DataProcessingException(String message) {
        super(message);
    }
}
