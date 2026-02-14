import java.util.Scanner;

public class MotorcycleFactory extends VehicleFactory {
    private String type;
    private int engineVolume;

    public MotorcycleFactory(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public IVehicle createVehicle() {
        return new Motorcycle(type, engineVolume);
    }

    public static MotorcycleFactory createFromUserInput(Scanner scanner) {
        System.out.println("=== Creating Motorcycle ===");
        System.out.print("Enter type (Sport/Touring/Cruiser): ");
        String type = scanner.nextLine();
        System.out.print("Enter engine volume (cc): ");
        int engineVolume = Integer.parseInt(scanner.nextLine());

        return new MotorcycleFactory(type, engineVolume);
    }
}