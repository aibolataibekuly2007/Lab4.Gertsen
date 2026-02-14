import java.util.Scanner;

public class TruckFactory extends VehicleFactory {
    private double loadCapacity;
    private int axles;

    public TruckFactory(double loadCapacity, int axles) {
        this.loadCapacity = loadCapacity;
        this.axles = axles;
    }

    @Override
    public IVehicle createVehicle() {
        return new Truck(loadCapacity, axles);
    }

    public static TruckFactory createFromUserInput(Scanner scanner) {
        System.out.println("=== Creating Truck ===");
        System.out.print("Enter load capacity (tons): ");
        double loadCapacity = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter number of axles: ");
        int axles = Integer.parseInt(scanner.nextLine());

        return new TruckFactory(loadCapacity, axles);
    }
}