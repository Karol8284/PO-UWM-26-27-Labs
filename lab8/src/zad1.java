import java.util.Scanner;

public class zad1 {


    public zad1(){
        System.out.println("zad1");

        Scanner sc = new Scanner(System.in);
        try{
            int a = Integer.parseInt(sc.nextLine());
            int b = sc.nextInt();
        }catch (NumberFormatException e){
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        new zad1();
    }

}
