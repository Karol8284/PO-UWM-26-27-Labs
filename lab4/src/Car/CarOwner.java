package Car;

import java.util.UUID;

public class CarOwner extends Car {
    private UUID id =  UUID.randomUUID();
    public CarOwner(String brand, String model, int numberOfDoors) {
        super(brand, model, numberOfDoors);
        id = UUID.randomUUID();
    }

    @Override
    public void showInformation() {
        super.showInformation();
        System.out.println("id: " + id);
    }
}
