public class NameDemo {

    public static void validateNames(String[] names) {

        class NameValidator {

            public boolean isValid(String name) {
                if(name != null && !name.isBlank() && name.length() >= 3) return true;

                return false;
            }
        }

        NameValidator validator = new NameValidator();

        for (String name : names) {
            if (validator.isValid(name)) {
                System.out.println(name + " — poprawna");
            } else {
                System.out.println(name + " — niepoprawna");
            }
        }
    }
}
