package Car;

public class Vehicle {
    private String brand;
    private String model;

    public Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
        showInformation();
    }
    protected void showInformation()
    {
        System.out.println("Car Information");
        System.out.println("Brand: " + this.brand);
        System.out.println("Model: " + this.model);
    }
}
