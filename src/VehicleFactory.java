public abstract class VehicleFactory {
    public abstract IVehicle createVehicle();

    public IVehicle createAndDrive() {
        IVehicle vehicle = createVehicle();
        vehicle.drive();
        return vehicle;
    }
}