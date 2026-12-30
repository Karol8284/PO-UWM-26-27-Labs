package Printable;

public class Invoice implements Printable {
    @Override
    public void print() {
        System.out.println("Drukowanie faktury");
    }

    @Override
    public void printHeader() {
        System.out.println(" Nadpisanie");
    }
}
