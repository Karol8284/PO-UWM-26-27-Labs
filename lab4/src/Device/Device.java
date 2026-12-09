package Device;

public class Device {
    protected String manufacturer;

    public Device() {
        showInformation();
        System.out.println("manufacturer: " + manufacturer);
    }

    protected void showInformation(){
        System.out.println(
            "manufacturer: " + this.manufacturer +
            ";");
    }

}
