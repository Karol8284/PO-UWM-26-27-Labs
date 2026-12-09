package Employee;

import java.util.UUID;

public class Developer extends Employee {
    protected double salary = 7000;


    @Override
    public double calculateSalary() {
        return salary * 1.12;
    }

    public Developer(String name, double salary)
    {
        super(name);
        this.salary = salary;
    }
}
