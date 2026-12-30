package Employee;

public class Developer extends Employee {
    private final double programmingBonus;

    public Developer(String name, double baseSalary, double programmingBonus) {
        super(name, baseSalary);
        this.programmingBonus = programmingBonus;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + programmingBonus;
    }
}
