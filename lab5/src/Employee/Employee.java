package Employee;

import java.util.UUID;

public class Employee {
    UUID id;
    String name;

    public Employee(String name) {
        this.id = UUID.randomUUID();
        this.name = name;
    }

    public double calculateSalary(){
        return 0;
    }
}
