package Employee;

public abstract class Employee {
    private final String name;
    private final double baseSalary;

    protected Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    protected double getBaseSalary() {
        return baseSalary;
    }

    public abstract double calculateSalary();

    public void printPayslip() {
        System.out.printf("%s: %.2f zł%n", name, calculateSalary());
    }
}
