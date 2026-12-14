import java.util.ArrayList;

public class Dealership {

    private ArrayList<Car> inventory;

    public Dealership() {
        inventory = new ArrayList<>();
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


}
