package Person;

public abstract class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public void showInformation() {
        System.out.println(
            "Person: " + this.name
        );
    }

}
