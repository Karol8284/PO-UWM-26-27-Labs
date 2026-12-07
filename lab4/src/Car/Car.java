package Car;

public class Car extends Vehicle {
    protected int numberOfDoors;

    public Car(String brand, String model, int numberOfDoors) {
        super(brand, model);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void showInformation() {
        super.showInformation();
        System.out.println("numberOfDoors: " + numberOfDoors);
    }
}
