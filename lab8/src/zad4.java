public class zad4 {

}

class InvalidEmailException extends  Exception {
    public InvalidEmailException(String message) {
        super(message);
    }

    public static void validateEmail(String email) throws InvalidEmailException {
        if(email ==  null){
            throw new InvalidEmailException("Email is null");
        }

        int atIndex = email.indexOf("@");
        int dotIndex = email.indexOf(".",atIndex + 1);

        if(atIndex == 0 || dotIndex == atIndex + 1 || dotIndex == email.length() -1){
            throw new InvalidEmailException("Invalid Email" + email);
        }
    }
}

// jakieś dziwne problemy z public static main miałem :(
class Main {
    public static void main(String[] args) {
        try {
            InvalidEmailException.validateEmail("jan@uwm.edu.pl");
            System.out.println("Email ok");

            InvalidEmailException.validateEmail("zly_email");
            System.out.println("To się już nie wypisze");
        } catch (InvalidEmailException e) {
            System.out.println("Błąd: " + e.getMessage());
        }
    }
}
