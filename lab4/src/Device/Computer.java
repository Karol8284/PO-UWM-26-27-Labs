package Device;

public class Computer extends Device {
    protected int ramGb;

    public Computer(int ramGb, String manufacturer){
        this.manufacturer = manufacturer;
        this.ramGb = ramGb;
    }

    @Override
    protected void showInformation() {
        super.showInformation();
        System.out.println("ramGb: " + ramGb);
    }
}
