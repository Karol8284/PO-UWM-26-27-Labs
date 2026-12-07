package Employee;

public class Employee extends Person {
    protected int position;

    public  void showInformation(){
        System.out.println(
            "firstName: " + " Nic "+
                "lastName: " + this.lastName +
            "position: " + this.position +
            ";");
    }

// Ponieważ pivatee blokuje dzeidziczenie
    // protected pozwala dziedziczyć po extends
    //

}
