public class Truck implements IVehicle {
    private double loadCapacity;
    private int axles;

    public Truck(double loadCapacity, int axles) {
        this.loadCapacity = loadCapacity;
        this.axles = axles;
    }

    @Override
    public void drive() {
        System.out.println("Driving truck with " + loadCapacity + "t capacity and " + axles + " axles");
    }

    @Override
    public void refuel() {
        System.out.println("Refueling truck with diesel");
    }

    @Override
    public String getInfo() {
        return "Truck [Load: " + loadCapacity + "t, Axles: " + axles + "]";
    }
}