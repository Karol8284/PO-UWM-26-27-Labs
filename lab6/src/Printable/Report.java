package Printable;

public class Report  implements Printable, Exportable, Savable{
    @Override
    public void print() {
        System.out.println("Drukowanie raportu");
    }

    @Override
    public String export() {
        return "Raport,2026";
    }

    @Override
    public void save() {
        System.out.println("Zapisano raport");
    }
}
