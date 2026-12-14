import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Dealership dealership = new Dealership();

        // Add sample vehicles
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

            String input = scanner.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    dealership.displayInventory();
                    break;

                case 2:
                    System.out.print("Make: ");
                    String make = scanner.nextLine();

                    System.out.print("Model: ");
                    String model = scanner.nextLine();

                    int year;
                    try {
                        System.out.print("Year: ");
                        year = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid year. Vehicle not added.");
                        break;
                    }

                    double price;
                    try {
                        System.out.print("Price: ");
                        price = Double.parseDouble(scanner.nextLine());

                        if (price < 0) {
                            System.out.println("Price cannot be negative.");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid price. Vehicle not added.");
                        break;
                    }

                    System.out.print("Color: ");
                    String color = scanner.nextLine();

                    int mileage;
                    try {
                        System.out.print("Mileage: ");
                        mileage = Integer.parseInt(scanner.nextLine());

                        if (mileage < 0) {
                            System.out.println("Mileage cannot be negative.");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid mileage. Vehicle not added.");
                        break;
                    }

                    Car newCar = new Car(
                            make, model, year,
                            price, color, mileage
                    );

                    dealership.addCar(newCar);
                    break;

                case 3:
                    System.out.print("Make: ");
                    String removeMake = scanner.nextLine();

                    System.out.print("Model: ");
                    String removeModel = scanner.nextLine();

                    int removeYear;
                    try {
                        System.out.print("Year: ");
                        removeYear = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid year.");
                        break;
                    }

                    dealership.removeCar(
                            removeMake, removeModel, removeYear
                    );
                    break;

                case 4:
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
