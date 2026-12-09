package Employee;

import java.util.UUID;

public class Tester extends Employee{
    protected double salary = 5600;

    public Tester(String name, double salary) {
        super(name);
        this.salary = salary;
    }

    @Override
    public double calculateSalary() {
        return salary * 1.12 - 600;
    }

}
