public class Bus implements IVehicle {
    private int passengerCapacity;
    private String routeNumber;

    public Bus(int passengerCapacity, String routeNumber) {
        this.passengerCapacity = passengerCapacity;
        this.routeNumber = routeNumber;
    }

    @Override
    public void drive() {
        System.out.println("Driving bus on route " + routeNumber + " with " + passengerCapacity + " passengers");
    }

    @Override
    public void refuel() {
        System.out.println("Refueling bus with diesel");
    }

    @Override
    public String getInfo() {
        return "Bus [Capacity: " + passengerCapacity + ", Route: " + routeNumber + "]";
    }
}