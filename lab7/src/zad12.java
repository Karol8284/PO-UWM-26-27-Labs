public class zad12 {
}
 abstract class Employee {
    private String name;

    protected Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public abstract double calculateSalary();
}
class Manager {

    private double baseSalary;
    private double bonus;

    public Manager(
        String name,
    double baseSalary,
    double bonus
    ) {
        super();

        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    public double calculateSalary() {
        return this.baseSalary
            + this.bonus;
    }
}
