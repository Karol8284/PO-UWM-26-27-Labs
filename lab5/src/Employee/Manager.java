package Employee;

import java.util.UUID;

public class Manager extends Employee {
    protected double salary = 6700;
    protected double bonus = 1.75;

    public Manager(String name, double salary, double bonus) {
        super(name);
        this.salary = salary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return this.salary * this.bonus;
    }

}
