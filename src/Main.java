import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<IVehicle> vehicles = new ArrayList<>();

        while (true) {
            System.out.println("\n=== Vehicle Factory System ===");
            System.out.println("1. Create Car");
            System.out.println("2. Create Motorcycle");
            System.out.println("3. Create Truck");
            System.out.println("4. Create Bus (New)");
            System.out.println("5. Create Electric Scooter (New)");
            System.out.println("6. Show all vehicles");
            System.out.println("7. Drive all vehicles");
            System.out.println("8. Refuel all vehicles");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    CarFactory carFactory = CarFactory.createFromUserInput(scanner);
                    vehicles.add(carFactory.createVehicle());
                    System.out.println("Car created successfully!");
                    break;

                case 2:
                    MotorcycleFactory motorcycleFactory = MotorcycleFactory.createFromUserInput(scanner);
                    vehicles.add(motorcycleFactory.createVehicle());
                    System.out.println("Motorcycle created successfully!");
                    break;

                case 3:
                    TruckFactory truckFactory = TruckFactory.createFromUserInput(scanner);
                    vehicles.add(truckFactory.createVehicle());
                    System.out.println("Truck created successfully!");
                    break;

                case 4:
                    BusFactory busFactory = BusFactory.createFromUserInput(scanner);
                    vehicles.add(busFactory.createVehicle());
                    System.out.println("Bus created successfully!");
                    break;

                case 5:
                    ElectricScooterFactory scooterFactory = ElectricScooterFactory.createFromUserInput(scanner);
                    vehicles.add(scooterFactory.createVehicle());
                    System.out.println("Electric Scooter created successfully!");
                    break;

                case 6:
                    System.out.println("\n=== All Vehicles ===");
                    if (vehicles.isEmpty()) {
                        System.out.println("No vehicles created yet.");
                    } else {
                        for (int i = 0; i < vehicles.size(); i++) {
                            System.out.println((i + 1) + ". " + vehicles.get(i).getInfo());
                        }
                    }
                    break;

                case 7:
                    System.out.println("\n=== Driving All Vehicles ===");
                    if (vehicles.isEmpty()) {
                        System.out.println("No vehicles to drive.");
                    } else {
                        for (IVehicle vehicle : vehicles) {
                            vehicle.drive();
                        }
                    }
                    break;

                case 8:
                    System.out.println("\n=== Refueling All Vehicles ===");
                    if (vehicles.isEmpty()) {
                        System.out.println("No vehicles to refuel.");
                    } else {
                        for (IVehicle vehicle : vehicles) {
                            vehicle.refuel();
                        }
                    }
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}