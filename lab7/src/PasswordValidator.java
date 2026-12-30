public class PasswordValidator {
    private class ValidationResult {
        private boolean valid;
        private String message;

        private ValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }
    }
    private ValidationResult validateInternal(String password) {
        if (password == null || password.length() < 8) {
            return new ValidationResult(
                false,
                "najmniej 8 znaków"
            );
        }

        return new ValidationResult(true, "poprawne");
    }

    public boolean isValid(String password) {
        return validateInternal(password).valid; // wywołuje to validateInternal daje mu hasło i odrazu wyciągam z neigo valid
    }


    public String getValidationMessage(String password) {
        return validateInternal(password).message;
    }


}
