public class zad2 {


}
public static int divide(int a, int b){
    return (int) a / b;
}

public static void main(String[] args) {
    try {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        System.out.println("Result: " +divide(a, b));
    } catch (Exception e) {
        System.out.println(e);
    }
}
