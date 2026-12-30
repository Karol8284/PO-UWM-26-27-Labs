public class zad9 {

    public static void test(int mode) {

        try {
            System.out.println("try");
            if (mode == 2 || mode == 3) {

                throw new RuntimeException("boom");
            }
        } catch (RuntimeException e) {
            System.out.println("catch");
            if (mode == 3) {
                throw e;
            }

        } finally {
            System.out.println("finally");
        }
    }

    public static void main(String[] args) {

        test(1);
        System.out.println("---");


        test(2);
        System.out.println("---");

        try {
            test(3);
        } catch (RuntimeException e) {
            System.out.println("zlapane w main");
        }
    }
}
