import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Dealership dealership = new Dealership();

        // Sample vehicles
        dealership.addCar(new Car(
                "Toyota", "Camry", 2024,
                25000, "Black", 15000
        ));

        dealership.addCar(new Car(
                "Honda", "Civic", 2023,
                22000, "White", 12000
        ));

        boolean running = true;

        while (running) {

            System.out.println("\n===== AUTODEALER =====");
            System.out.println("1. View Inventory");
            System.out.println("2. Add Vehicle");
            System.out.println("3. Remove Vehicle");
            System.out.println("4. Search Vehicles");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    dealership.displayInventory();
                    break;

                case 2:
                    System.out.print("Make: ");
                    String make = scanner.nextLine();

                    System.out.print("Model: ");
                    String model = scanner.nextLine();

                    System.out.print("Year: ");
                    int year = scanner.nextInt();

                    System.out.print("Price: ");
                    double price = scanner.nextDouble();

                    scanner.nextLine();

                    System.out.print("Color: ");
                    String color = scanner.nextLine();

                    System.out.print("Mileage: ");
                    int mileage = scanner.nextInt();

                    scanner.nextLine();

                    Car newCar = new Car(
                            make, model, year,
                            price, color, mileage
                    );

                    dealership.addCar(newCar);
                    break;

                case 3:
                    scanner.nextLine();

                    System.out.print("Make: ");
                    String removeMake = scanner.nextLine();

                    System.out.print("Model: ");
                    String removeModel = scanner.nextLine();

                    System.out.print("Year: ");
                    int removeYear = scanner.nextInt();

                    scanner.nextLine();

                    dealership.removeCar(
                            removeMake, removeModel, removeYear
                    );
                    break;

                case 4:
                    scanner.nextLine();

                    System.out.print("Enter make or model: ");
                    String search = scanner.nextLine();

                    dealership.searchCars(search);
                    break;

                case 5:
                    running = false;
                    System.out.println("Thank you for visiting AutoDealer!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}
