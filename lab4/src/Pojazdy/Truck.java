package Pojazdy;

public class Truck extends Car{
    @Override
    public String toString() {
        return super.toString();
    }

    public Truck(int batteryCapacityWh, String manufacturer) {
        super(batteryCapacityWh, manufacturer);
    }
}
