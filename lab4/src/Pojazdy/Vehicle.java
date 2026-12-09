package Pojazdy;

import java.util.UUID;

public class Vehicle {
    protected UUID id;
    protected String manufacturer;
    protected String type;

    public Vehicle(String manufacturer, String type) {
        this.id = UUID.randomUUID();
        this.manufacturer = manufacturer;
        this.type = "Vehicle";
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
            "batteryCapacityWh=" + id +
            ", manufacturer='" + manufacturer + '\'' +
            ", Type='" + type + '\'' +
            '}';
    }
}
