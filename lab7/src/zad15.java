abstract class Employee2 {
    public abstract double calculateSalary();
}
class Developer2 extends Employee2 {
    private double salary;

    public Developer2(String name,double salary) {
        this.salary = salary;
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}
class Manager2 extends Employee2 {
    private double baseSalary;
    private double bonus;

    public Manager2(double baseSalary, double bonus) {
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }
}
// Problem jest że Employye już istanieje nie chcę tego zmieniać więc tak zostawie powinno chipotetycznie dizałąć
