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
            System.out.println("5. Add Customer");
            System.out.println("6. View Customer Waiting List");
            System.out.println("7. Serve Next Customer");
            System.out.println("8. View a Specific Vehicle");
            System.out.println("9. View Recently Viewed Cars");
            System.out.println("10. Remove Most Recently Viewed Car");
            System.out.println("11. Exit");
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
                    System.out.print("First name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Last name: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Phone number: ");
                    String phone = scanner.nextLine();

                    System.out.print("Email address: ");
                    String email = scanner.nextLine();

                    System.out.print("Street address: ");
                    String street = scanner.nextLine();

                    System.out.print("City: ");
                    String city = scanner.nextLine();

                    System.out.print("State: ");
                    String state = scanner.nextLine();

                    System.out.print("ZIP code: ");
                    String zip = scanner.nextLine();

                    System.out.print("Reason for visit: ");
                    String reason = scanner.nextLine();

                    System.out.print("Vehicle interested in: ");
                    String vehicle = scanner.nextLine();

                    Customer newCustomer = new Customer(
                            firstName, lastName, phone, email,
                            street, city, state, zip, reason, vehicle
                    );

                    dealership.addCustomer(newCustomer);
                    break;

                case 6:
                    dealership.displayCustomerQueue();
                    break;

                case 7:
                    dealership.serveNextCustomer();
                    break;

                case 8:
                    System.out.print("Enter make: ");
                    String viewedMake = scanner.nextLine();

                    System.out.print("Enter model: ");
                    String viewedModel = scanner.nextLine();

                    int viewedYear;
                    try {
                        System.out.print("Enter year: ");
                        viewedYear = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid year.");
                        break;
                    }

                    dealership.viewCar(
                            viewedMake, viewedModel, viewedYear
                    );
                    break;

                case 9:
                    dealership.displayRecentlyViewed();
                    break;

                case 10:
                    dealership.removeLastViewed();
                    break;

                case 11:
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
