package Employee;

public class Manager extends Employee{
    protected Manager(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return 6000;
    }
}
