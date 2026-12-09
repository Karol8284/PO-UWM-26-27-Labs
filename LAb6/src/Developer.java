public class Developer extends Employee{

    public Developer(){
        this.baseSalary = 5000;
    }

    @Override
    public double calculateSalary() {
        return baseSalary * 12;
    }
}
