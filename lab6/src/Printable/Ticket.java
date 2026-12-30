package Printable;

public class Ticket implements Printable{
    @Override
    public void print() {
        System.out.println("Ticket");
    }

    @Override
    public void printHeader() {
        Printable.super.printHeader();
    }
}
