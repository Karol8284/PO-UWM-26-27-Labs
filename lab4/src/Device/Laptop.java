package Device;

public class Laptop extends Computer {
    public  int batteryCapacityWh;

    public Laptop(int batteryCapacityWh, int ramGb, String manufacturer) {
        super(ramGb, manufacturer);
        this.batteryCapacityWh = batteryCapacityWh;
    }

    @Override
    protected void showInformation() {
        super.showInformation();
        System.out.println("batteryCapacityWh: " + batteryCapacityWh);
    }
}
