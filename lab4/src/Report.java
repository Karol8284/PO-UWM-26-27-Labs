public class Report extends  Document{
    private int batteryCapacityWh;
    private int ramGb;
    private String manufacturer;

    public Report(int batteryCapacityWh, int ramGb, String manufacturer) {

    }

    @Override
    public Document copy() {
        return this;
    }
}
