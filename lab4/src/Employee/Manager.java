package Employee;

public class Manager extends Employee{
    public  String departmentName;

    public Manager(String departmentName)
    {
        this.departmentName = departmentName;
        showInformation();
    }

    @Override
    public void showInformation() {
        super.showInformation();
        System.out.println("Department Name: " + departmentName);
    }
}
