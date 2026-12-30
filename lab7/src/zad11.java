public class zad11 {
}
class A {

    public A() {
        System.out.println("A()");
    }

    public void show() {
        System.out.println("A.show");
    }
}
class B extends A {

    public B() {
        System.out.println("B()");
    }

    @Override
    public void show() {
        System.out.println("B.show");
    }
}
class Main2 {

    public static void main(String[] args) {
        A object = new B(); // A -> B ==> A.show -> B.show
        // Więc:

        // A()
        // B()
        // B.show
        object.show();
    }
}
