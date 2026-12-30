public class zad6 {
    final int minimumLength = 5; // final będize oznaczał że po pierwszyn przypisaniu nie da się jej zmienić

    class Validator {

        public boolean isValid(
            String value
        ) {
            return value != null
                && value.length()
                >= minimumLength;
        }
    }

}
