import java.util.Scanner;

public class ElectricScooterFactory extends VehicleFactory {
    private int batteryCapacity;
    private int maxSpeed;

    public ElectricScooterFactory(int batteryCapacity, int maxSpeed) {
        this.batteryCapacity = batteryCapacity;
        this.maxSpeed = maxSpeed;
    }

    @Override
    public IVehicle createVehicle() {
        return new ElectricScooter(batteryCapacity, maxSpeed);
    }

    public static ElectricScooterFactory createFromUserInput(Scanner scanner) {
        System.out.println("=== Creating Electric Scooter ===");
        System.out.print("Enter battery capacity (Wh): ");
        int batteryCapacity = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter max speed (km/h): ");
        int maxSpeed = Integer.parseInt(scanner.nextLine());

        return new ElectricScooterFactory(batteryCapacity, maxSpeed);
    }
}