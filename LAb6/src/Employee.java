public abstract class Employee {
    protected String name;
    protected float baseSalary;

    public abstract double calculateSalary();

    public void printPayslip(){
        calculateSalary();
    }


}
