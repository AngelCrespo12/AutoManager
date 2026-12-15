import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Dealership {

    private ArrayList<Car> inventory;
    private Queue<Customer> customerQueue;
    private Stack<Car> recentlyViewedCars;
    private ArrayList<Purchase> purchaseHistory;

    public Dealership() {
        inventory = new ArrayList<>();
        customerQueue = new LinkedList<>();
        recentlyViewedCars = new Stack<>();
        purchaseHistory = new ArrayList<>();
    }

    public void addCar(Car car) {
        inventory.add(car);
        System.out.println("Vehicle added successfully!");
    }


    public void removeCar(String make, String model, int year) {

        for (int i = 0; i < inventory.size(); i++) {

            Car car = inventory.get(i);

            if (car.getMake().equalsIgnoreCase(make)
                    && car.getModel().equalsIgnoreCase(model)
                    && car.getYear() == year) {

                inventory.remove(i);
                System.out.println("Vehicle removed successfully!");
                return;
            }
        }

        System.out.println("Vehicle not found.");
    }


    public void displayInventory() {

        if (inventory.isEmpty()) {
            System.out.println("The inventory is currently empty.");
            return;
        }

        for (Car car : inventory) {
            System.out.println(car);
        }
    }


    public void searchCars(String searchTerm) {

        boolean found = false;

        for (Car car : inventory) {

            if (car.getMake().equalsIgnoreCase(searchTerm)
                    || car.getModel().equalsIgnoreCase(searchTerm)) {

                System.out.println(car);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching vehicles found.");
        }
    }


    public int getInventorySize() {
        return inventory.size();
    }

    public Queue<Customer> getCustomerQueue() {
        return customerQueue;
    }

    public Stack<Car> getRecentlyViewedCars() {
        return recentlyViewedCars;
    }

    // Add a customer to the waiting list
    public void addCustomer(Customer customer) {
        customerQueue.add(customer);
        System.out.println(customer.getName() + " has been added to the waiting list.");
    }

    // Help the next customer in line
    public void serveNextCustomer() {

        if (customerQueue.isEmpty()) {
            System.out.println("There are no customers waiting.");
            return;
        }

        Customer customer = customerQueue.poll();

        System.out.println("Now helping: " + customer);
    }

    // Display all customers waiting
    public void displayCustomerQueue() {

        if (customerQueue.isEmpty()) {
            System.out.println("The customer waiting list is empty.");
            return;
        }

        System.out.println("\n===== CUSTOMER WAITING LIST =====");

        for (Customer customer : customerQueue) {
            System.out.println(customer);
        }
    }

    // Add a car to the recently viewed history
    public void viewCar(Car car) {
        recentlyViewedCars.remove(car);
        recentlyViewedCars.push(car);
    }

    // Display recently viewed vehicles
    public void displayRecentlyViewed() {

        if (recentlyViewedCars.isEmpty()) {
            System.out.println("No recently viewed vehicles.");
            return;
        }

        System.out.println("\n===== RECENTLY VIEWED VEHICLES =====");

        for (int i = recentlyViewedCars.size() - 1; i >= 0; i--) {
            System.out.println(recentlyViewedCars.get(i));
        }
    }

    // Remove the most recently viewed vehicle
    public void removeLastViewed() {

        if (recentlyViewedCars.isEmpty()) {
            System.out.println("No viewing history to remove.");
            return;
        }

        Car car = recentlyViewedCars.pop();

        System.out.println("Removed from history: " + car.getMake()
                + " " + car.getModel());
    }


    public void viewCar(String make, String model, int year) {

        for (Car car : inventory) {

            if (car.getMake().equalsIgnoreCase(make)
                    && car.getModel().equalsIgnoreCase(model)
                    && car.getYear() == year) {

                System.out.println("\nVehicle Details:");
                System.out.println(car);

                viewCar(car);
                return;
            }
        }

        System.out.println("Vehicle not found.");
    }

    public void saveCars() {

        try {
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("cars.txt")
            );

            for (Car car : inventory) {

                writer.write(
                        car.getMake() + "|" +
                                car.getModel() + "|" +
                                car.getYear() + "|" +
                                car.getPrice() + "|" +
                                car.getColor() + "|" +
                                car.getMileage() + "|" +
                                car.isAvailable()
                );

                writer.newLine();
            }

            writer.close();

            System.out.println("Vehicle inventory saved!");

        } catch (IOException e) {
            System.out.println("Error saving vehicle inventory.");
        }
    }

    public void loadCars() {

        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader("cars.txt")
            );

            inventory.clear();

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length == 7) {

                    Car car = new Car(
                            data[0],
                            data[1],
                            Integer.parseInt(data[2]),
                            Double.parseDouble(data[3]),
                            data[4],
                            Integer.parseInt(data[5])
                    );

                    car.setAvailable(Boolean.parseBoolean(data[6]));

                    inventory.add(car);
                }
            }

            reader.close();

            System.out.println("Vehicle inventory loaded!");

        } catch (IOException e) {
            System.out.println("No saved vehicle inventory found.");
        }
    }

    public void saveCustomers() {

        try {
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("customers.txt")
            );

            for (Customer customer : customerQueue) {

                writer.write(
                        customer.getFirstName() + "|" +
                                customer.getLastName() + "|" +
                                customer.getPhoneNumber() + "|" +
                                customer.getEmail() + "|" +
                                customer.getStreetAddress() + "|" +
                                customer.getCity() + "|" +
                                customer.getState() + "|" +
                                customer.getZipCode() + "|" +
                                customer.getReasonForVisit() + "|" +
                                customer.getVehicleInterestedIn()
                );

                writer.newLine();
            }

            writer.close();

            System.out.println("Customer queue saved!");

        } catch (IOException e) {
            System.out.println("Error saving customer queue.");
        }
    }



    public void loadCustomers() {

        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader("customers.txt")
            );

            customerQueue.clear();

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 10) {

                    Customer customer = new Customer(
                            data[0],
                            data[1],
                            data[2],
                            data[3],
                            data[4],
                            data[5],
                            data[6],
                            data[7],
                            data[8],
                            data[9]
                    );

                    customerQueue.add(customer);
                }
            }

            reader.close();

            System.out.println("Customer queue loaded!");

        } catch (IOException e) {
            System.out.println("No saved customer queue found.");
        }
    }


    public void saveRecentlyViewed() {

        try {
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("recentlyViewed.txt")
            );

            for (int i = recentlyViewedCars.size() - 1; i >= 0; i--) {

                Car car = recentlyViewedCars.get(i);

                writer.write(
                        car.getMake() + "|" +
                                car.getModel() + "|" +
                                car.getYear() + "|" +
                                car.getPrice() + "|" +
                                car.getColor() + "|" +
                                car.getMileage() + "|" +
                                car.isAvailable()
                );

                writer.newLine();
            }

            writer.close();

            System.out.println("Recently viewed cars saved!");

        } catch (IOException e) {
            System.out.println("Error saving recently viewed cars.");
        }
    }

    public void loadRecentlyViewed() {

        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader("recentlyViewed.txt")
            );

            recentlyViewedCars.clear();

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length == 7) {

                    Car car = new Car(
                            data[0],
                            data[1],
                            Integer.parseInt(data[2]),
                            Double.parseDouble(data[3]),
                            data[4],
                            Integer.parseInt(data[5])
                    );

                    car.setAvailable(Boolean.parseBoolean(data[6]));

                    recentlyViewedCars.push(car);
                }
            }

            reader.close();

            System.out.println("Recently viewed cars loaded!");

        } catch (IOException e) {
            System.out.println("No saved recently viewed cars found.");
        }
    }

    public void recordPurchase(Purchase purchase) {
        purchaseHistory.add(purchase);
    }

    public boolean purchaseVehicle(Car car, Customer customer) {

        if (!car.isAvailable()) {
            return false;
        }

        Purchase purchase = new Purchase(
                customer.getName(),
                car.getMake(),
                car.getModel(),
                car.getYear(),
                car.getPrice(),
                java.time.LocalDate.now().toString()
        );

        car.setAvailable(false);

        purchaseHistory.add(purchase);
        inventory.remove(car);

        return true;
    }

    public ArrayList<Purchase> getPurchaseHistory() {
        return purchaseHistory;
    }

    public void savePurchaseHistory() {

        try {
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("purchaseHistory.txt")
            );

            for (Purchase purchase : purchaseHistory) {

                writer.write(
                        purchase.getCustomerName() + "|" +
                                purchase.getCarMake() + "|" +
                                purchase.getCarModel() + "|" +
                                purchase.getCarYear() + "|" +
                                purchase.getPurchasePrice() + "|" +
                                purchase.getPurchaseDate()
                );

                writer.newLine();
            }

            writer.close();

            System.out.println("Purchase history saved!");

        } catch (IOException e) {
            System.out.println("Error saving purchase history.");
        }
    }

    public void loadPurchaseHistory() {

        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader("purchaseHistory.txt")
            );

            purchaseHistory.clear();

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length == 6) {

                    Purchase purchase = new Purchase(
                            data[0],
                            data[1],
                            data[2],
                            Integer.parseInt(data[3]),
                            Double.parseDouble(data[4]),
                            data[5]
                    );

                    purchaseHistory.add(purchase);
                }
            }

            reader.close();

            System.out.println("Purchase history loaded!");

        } catch (IOException e) {
            System.out.println("No purchase history found yet.");
        }
    }

    public ArrayList<Car> getInventory() {
        return inventory;
    }

}
