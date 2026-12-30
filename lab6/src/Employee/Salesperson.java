package Employee;

public class Salesperson extends Employee {
    protected Salesperson(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return 5000 * 1.4;
    }
}
