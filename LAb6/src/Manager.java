public class Manager extends Employee{
    public Manager(){
        this.baseSalary = 15000;
    }
    @Override
    public double calculateSalary() {
        return baseSalary * 12;
    }
}
