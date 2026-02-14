public class ElectricScooter implements IVehicle {
    private int batteryCapacity;
    private int maxSpeed;

    public ElectricScooter(int batteryCapacity, int maxSpeed) {
        this.batteryCapacity = batteryCapacity;
        this.maxSpeed = maxSpeed;
    }

    @Override
    public void drive() {
        System.out.println("Riding electric scooter with " + batteryCapacity + "Wh battery");
    }

    @Override
    public void refuel() {
        System.out.println("Charging electric scooter for " + batteryCapacity + "Wh battery");
    }

    @Override
    public String getInfo() {
        return "ElectricScooter [Battery: " + batteryCapacity + "Wh, Max Speed: " + maxSpeed + "km/h]";
    }
}