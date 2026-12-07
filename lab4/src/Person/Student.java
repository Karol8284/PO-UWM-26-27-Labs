package Person;

public class Student extends Person{
    private int albumNumber;

    public Student(int albumNumber, String name) {
        super(name);
        this.albumNumber = albumNumber;
    }

    @Override
    public void showInformation() {
        super.showInformation();
        System.out.println(
            "albumNumber: "  + this.albumNumber
        );
    }
}
