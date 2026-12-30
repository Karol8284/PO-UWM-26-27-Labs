public class zad3 {



}
public static void checkAge(int age) throws IllegalAccessException {

    if(age < 18){
        throw new IllegalAccessException("poniżej 18");
    }
}

static void main() {
    try {
        checkAge(20);
        checkAge(20);
    }catch (Exception e){
        System.out.println(e);
    }
}
