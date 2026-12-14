import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Dealership {

    private ArrayList<Car> inventory;
    private Queue<Customer> customerQueue;
    private Stack<Car> recentlyViewedCars;

    public Dealership() {
        inventory = new ArrayList<>();
        customerQueue = new LinkedList<>();
        recentlyViewedCars = new Stack<>();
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

    public ArrayList<Car> getInventory() {
        return inventory;
    }

}
