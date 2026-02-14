import java.util.Scanner;

public class CarFactory extends VehicleFactory {
    private String brand;
    private String model;
    private String fuelType;

    public CarFactory(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public IVehicle createVehicle() {
        return new Car(brand, model, fuelType);
    }

    public static CarFactory createFromUserInput(Scanner scanner) {
        System.out.println("=== Creating Car ===");
        System.out.print("Enter brand: ");
        String brand = scanner.nextLine();
        System.out.print("Enter model: ");
        String model = scanner.nextLine();
        System.out.print("Enter fuel type (Petrol/Diesel/Electric): ");
        String fuelType = scanner.nextLine();

        return new CarFactory(brand, model, fuelType);
    }
}