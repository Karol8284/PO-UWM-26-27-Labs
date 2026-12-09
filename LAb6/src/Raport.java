public class Raport implements Printable, Exportable, Savable{
    private final String title;

    public Raport() {
        this("Monthly report");
    }

    public Raport(String title) {
        this.title = title;
    }

    @Override
    public void print() {
        System.out.println(title);
    }

    @Override
    public String export() {
        return "EXPORT:" + title;
    }

    @Override
    public void save(String fileName) {
        System.out.println("Saved '" + title + "' to " + fileName);
    }
}
