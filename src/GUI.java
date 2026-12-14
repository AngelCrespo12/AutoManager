import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Stack;

public class GUI {

    private JFrame frame;
    private Dealership dealership;
    private JPanel contentPanel;

    public GUI() {

        dealership = new Dealership();
        dealership.loadCars();
        dealership.loadCustomers();
        dealership.loadRecentlyViewed();

        // Add sample vehicles if inventory is empty
        if (dealership.getInventorySize() == 0) {
            dealership.addCar(new Car(
                    "Toyota", "Camry", 2024,
                    25000, "Black", 15000
            ));

            dealership.addCar(new Car(
                    "Honda", "Civic", 2023,
                    22000, "White", 12000
            ));
        }

        frame = new JFrame("AutoDealer Management System");

        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {

                dealership.saveCars();
                dealership.saveCustomers();
                dealership.saveRecentlyViewed();

                frame.dispose();
            }
        });
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel("AutoDealer Management System");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        frame.add(title, BorderLayout.NORTH);

        // Navigation panel
        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(new GridLayout(4, 1, 10, 10));
        navigationPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 15, 20, 15)
        );

        JButton inventoryButton = new JButton("Inventory");
        JButton customersButton = new JButton("Customers");
        JButton recentlyViewedButton = new JButton("Recently Viewed");
        JButton exitButton = new JButton("Exit");

        navigationPanel.add(inventoryButton);
        navigationPanel.add(customersButton);
        navigationPanel.add(recentlyViewedButton);
        navigationPanel.add(exitButton);

        frame.add(navigationPanel, BorderLayout.WEST);

        // Main content area
        contentPanel = new JPanel(new BorderLayout());

        JLabel welcomeLabel = new JLabel(
                "Welcome to AutoDealer!",
                SwingConstants.CENTER
        );

        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 22));

        contentPanel.add(welcomeLabel, BorderLayout.CENTER);

        frame.add(contentPanel, BorderLayout.CENTER);

        // Button actions
        inventoryButton.addActionListener(e -> showInventory());
        customersButton.addActionListener(e -> showCustomers());
        recentlyViewedButton.addActionListener(e -> showRecentlyViewed());

        exitButton.addActionListener(e -> {

            dealership.saveCars();
            dealership.saveCustomers();
            dealership.saveRecentlyViewed();

            frame.dispose();
        });

        frame.setVisible(true);
    }

    private void addVehicle() {

        try {
            String make = JOptionPane.showInputDialog(frame, "Enter make:");

            if (make == null || make.trim().isEmpty()) {
                return;
            }

            String model = JOptionPane.showInputDialog(frame, "Enter model:");

            if (model == null || model.trim().isEmpty()) {
                return;
            }

            int year = Integer.parseInt(
                    JOptionPane.showInputDialog(frame, "Enter year:")
            );

            double price = Double.parseDouble(
                    JOptionPane.showInputDialog(frame, "Enter price:")
            );

            String color = JOptionPane.showInputDialog(frame, "Enter color:");

            if (color == null || color.trim().isEmpty()) {
                return;
            }

            int mileage = Integer.parseInt(
                    JOptionPane.showInputDialog(frame, "Enter mileage:")
            );

            if (year <= 0 || price < 0 || mileage < 0) {
                JOptionPane.showMessageDialog(frame, "Please enter valid vehicle information.");
                return;
            }

            Car car = new Car(make, model, year, price, color, mileage);

            dealership.addCar(car);

            JOptionPane.showMessageDialog(frame, "Vehicle added successfully!");

            showInventory();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter valid numbers.");
        }
    }

    private void editVehicle(JTable table) {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Please select a vehicle first."
            );
            return;
        }

        Car car = dealership.getInventory().get(selectedRow);

        try {
            String make = JOptionPane.showInputDialog(
                    frame, "Enter make:", car.getMake()
            );

            if (make == null || make.trim().isEmpty()) return;

            String model = JOptionPane.showInputDialog(
                    frame, "Enter model:", car.getModel()
            );

            if (model == null || model.trim().isEmpty()) return;

            String yearInput = JOptionPane.showInputDialog(
                    frame, "Enter year:", car.getYear()
            );

            if (yearInput == null) return;

            String priceInput = JOptionPane.showInputDialog(
                    frame, "Enter price:", car.getPrice()
            );

            if (priceInput == null) return;

            String color = JOptionPane.showInputDialog(
                    frame, "Enter color:", car.getColor()
            );

            if (color == null || color.trim().isEmpty()) return;

            String mileageInput = JOptionPane.showInputDialog(
                    frame, "Enter mileage:", car.getMileage()
            );

            if (mileageInput == null) return;

            int year = Integer.parseInt(yearInput);
            double price = Double.parseDouble(priceInput);
            int mileage = Integer.parseInt(mileageInput);

            if (year <= 0 || price < 0 || mileage < 0) {
                JOptionPane.showMessageDialog(
                        frame, "Please enter valid vehicle information."
                );
                return;
            }

            car.setMake(make);
            car.setModel(model);
            car.setYear(year);
            car.setPrice(price);
            car.setColor(color);
            car.setMileage(mileage);

            JOptionPane.showMessageDialog(
                    frame, "Vehicle updated successfully!"
            );

            showInventory();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    frame, "Please enter valid numbers."
            );
        }
    }


    private void removeVehicle(JTable table) {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(frame, "Please select a vehicle first.");
            return;
        }

        String make = table.getValueAt(selectedRow, 0).toString();
        String model = table.getValueAt(selectedRow, 1).toString();
        int year = Integer.parseInt(
                table.getValueAt(selectedRow, 2).toString()
        );

        int confirmation = JOptionPane.showConfirmDialog(
                frame,
                "Are you sure you want to remove this vehicle?",
                "Confirm Removal",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation == JOptionPane.YES_OPTION) {
            dealership.removeCar(make, model, year);
            showInventory();
        }
    }

    private void viewSelectedCar(JTable table) {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Please select a vehicle first."
            );
            return;
        }

        Car selectedCar = dealership.getInventory().get(selectedRow);

        dealership.viewCar(selectedCar);

        JOptionPane.showMessageDialog(
                frame,
                "Vehicle added to recently viewed cars!"
        );
    }

    // Display vehicle inventory
    private void showInventory() {

        contentPanel.removeAll();

        String[] columns = {
                "Make", "Model", "Year",
                "Price", "Color", "Mileage", "Available"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Car car : dealership.getInventory()) {

            Object[] row = {
                    car.getMake(),
                    car.getModel(),
                    car.getYear(),
                    car.getPrice(),
                    car.getColor(),
                    car.getMileage(),
                    car.isAvailable()
            };

            model.addRow(row);
        }

        JTable inventoryTable = new JTable(model);

        JLabel inventoryTitle = new JLabel(
                "Vehicle Inventory",
                SwingConstants.CENTER
        );

        inventoryTitle.setFont(new Font("Arial", Font.BOLD, 20));
        inventoryTitle.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        contentPanel.add(inventoryTitle, BorderLayout.NORTH);
        contentPanel.add(
                new JScrollPane(inventoryTable),
                BorderLayout.CENTER
        );

        JPanel buttonPanel = new JPanel();

        JButton addButton = new JButton("Add Vehicle");
        JButton removeButton = new JButton("Remove Vehicle");
        JButton viewButton = new JButton("View Selected Car");
        JButton editButton = new JButton("Edit Vehicle");

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(editButton);

        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addVehicle());
        removeButton.addActionListener(e -> removeVehicle(inventoryTable));
        viewButton.addActionListener(e -> viewSelectedCar(inventoryTable));
        editButton.addActionListener(e -> editVehicle(inventoryTable));

        contentPanel.revalidate();
        contentPanel.repaint();
    }


    private void showCustomers() {

        contentPanel.removeAll();

        JLabel title = new JLabel(
                "Customer Management",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 20));

        DefaultListModel<String> listModel = new DefaultListModel<>();

        for (Customer customer : dealership.getCustomerQueue()) {
            listModel.addElement(customer.toString());
        }

        JList<String> customerList = new JList<>(listModel);

        JPanel buttonPanel = new JPanel();

        JButton addButton = new JButton("Add Customer");
        JButton serveButton = new JButton("Serve Next Customer");
        JButton editButton = new JButton("Edit Customer");

        buttonPanel.add(addButton);
        buttonPanel.add(serveButton);
        buttonPanel.add(editButton);

        contentPanel.add(title, BorderLayout.NORTH);
        contentPanel.add(new JScrollPane(customerList), BorderLayout.CENTER);
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addCustomer());

        serveButton.addActionListener(e -> {
            dealership.serveNextCustomer();
            showCustomers();
        });

        editButton.addActionListener(e -> editCustomer(customerList));

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void addCustomer() {

        String name = JOptionPane.showInputDialog(
                frame, "Enter customer name:"
        );

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        String reason = JOptionPane.showInputDialog(
                frame, "Enter reason for visit:"
        );

        if (reason == null || reason.trim().isEmpty()) {
            return;
        }

        Customer customer = new Customer(name, reason);

        dealership.addCustomer(customer);

        showCustomers();
    }

    private void editCustomer(JList<String> customerList) {

        int selectedIndex = customerList.getSelectedIndex();

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Please select a customer first."
            );
            return;
        }

        Customer customer = (Customer) dealership.getCustomerQueue()
                .toArray()[selectedIndex];

        String name = JOptionPane.showInputDialog(
                frame,
                "Enter customer name:",
                customer.getName()
        );

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        String reason = JOptionPane.showInputDialog(
                frame,
                "Enter reason for visit:",
                customer.getReasonForVisit()
        );

        if (reason == null || reason.trim().isEmpty()) {
            return;
        }

        customer.setName(name);
        customer.setReasonForVisit(reason);

        JOptionPane.showMessageDialog(
                frame,
                "Customer updated successfully!"
        );

        showCustomers();
    }

    private void showRecentlyViewed() {

        contentPanel.removeAll();

        JLabel title = new JLabel(
                "Recently Viewed Cars",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 20));

        DefaultListModel<String> listModel = new DefaultListModel<>();

        // Display cars from newest viewed to oldest viewed
        Stack<Car> viewedCars = dealership.getRecentlyViewedCars();

        for (int i = viewedCars.size() - 1; i >= 0; i--) {
            listModel.addElement(viewedCars.get(i).toString());
        }

        JList<String> carList = new JList<>(listModel);

        contentPanel.add(title, BorderLayout.NORTH);
        contentPanel.add(new JScrollPane(carList), BorderLayout.CENTER);

        contentPanel.revalidate();
        contentPanel.repaint();
    }


    public static void main(String[] args) {
        new GUI();
    }
}
