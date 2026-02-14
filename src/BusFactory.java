import java.util.Scanner;

public class BusFactory extends VehicleFactory {
    private int passengerCapacity;
    private String routeNumber;

    public BusFactory(int passengerCapacity, String routeNumber) {
        this.passengerCapacity = passengerCapacity;
        this.routeNumber = routeNumber;
    }

    @Override
    public IVehicle createVehicle() {
        return new Bus(passengerCapacity, routeNumber);
    }

    public static BusFactory createFromUserInput(Scanner scanner) {
        System.out.println("=== Creating Bus ===");
        System.out.print("Enter passenger capacity: ");
        int passengerCapacity = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter route number: ");
        String routeNumber = scanner.nextLine();

        return new BusFactory(passengerCapacity, routeNumber);
    }
}