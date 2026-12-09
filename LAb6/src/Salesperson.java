public class Salesperson extends Employee{

    public Salesperson(){
        this.baseSalary = 7500;
    }

    @Override
    public double calculateSalary() {
        return baseSalary * 12;
    }
}
