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
        dealership.loadPurchaseHistory();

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
        frame.setMinimumSize(new Dimension(750, 500));
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {

                dealership.saveCars();
                dealership.saveCustomers();
                dealership.saveRecentlyViewed();
                dealership.savePurchaseHistory();

                frame.dispose();
            }
        });
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // Title
        // Title
        JLabel title = new JLabel("AutoDealer Management System");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(30, 60, 100));
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(25, 10, 25, 10));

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
        JButton purchaseHistoryButton = new JButton("Purchase History");
        JButton exitButton = new JButton("Exit");

// Style navigation buttons
        Font buttonFont = new Font("Arial", Font.BOLD, 14);

        inventoryButton.setFont(buttonFont);
        customersButton.setFont(buttonFont);
        recentlyViewedButton.setFont(buttonFont);
        exitButton.setFont(buttonFont);

        inventoryButton.setFocusPainted(false);
        customersButton.setFocusPainted(false);
        recentlyViewedButton.setFocusPainted(false);
        exitButton.setFocusPainted(false);

        navigationPanel.add(inventoryButton);
        navigationPanel.add(customersButton);
        navigationPanel.add(recentlyViewedButton);
        navigationPanel.add(purchaseHistoryButton);
        navigationPanel.add(exitButton);

        frame.add(navigationPanel, BorderLayout.WEST);

        // Main content area
        contentPanel = new JPanel(new BorderLayout());

        JPanel welcomePanel = new JPanel(new GridLayout(2, 1, 5, 5));

        JLabel welcomeLabel = new JLabel(
                "Welcome to AutoDealer!",
                SwingConstants.CENTER
        );

        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel descriptionLabel = new JLabel(
                "Manage vehicle inventory, customers, and recently viewed cars.",
                SwingConstants.CENTER
        );

        descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        welcomePanel.add(welcomeLabel);
        welcomePanel.add(descriptionLabel);

        contentPanel.add(welcomePanel, BorderLayout.CENTER);

        frame.add(contentPanel, BorderLayout.CENTER);

        // Button actions
        inventoryButton.addActionListener(e -> showInventory());
        customersButton.addActionListener(e -> showCustomers());
        recentlyViewedButton.addActionListener(e -> showRecentlyViewed());
        purchaseHistoryButton.addActionListener(e -> showPurchaseHistory());
        exitButton.addActionListener(e -> {

            dealership.saveCars();
            dealership.saveCustomers();
            dealership.saveRecentlyViewed();
            dealership.savePurchaseHistory();

            frame.dispose();
        });

        frame.setVisible(true);
    }

    private void addVehicle() {

        String make;
        String model;
        String color;

        // Get vehicle make
        while (true) {
            make = JOptionPane.showInputDialog(frame, "Enter make:");

            if (make == null) return;

            if (!make.trim().isEmpty()) break;

            JOptionPane.showMessageDialog(frame, "Make cannot be blank.");
        }

        // Get vehicle model
        while (true) {
            model = JOptionPane.showInputDialog(frame, "Enter model:");

            if (model == null) return;

            if (!model.trim().isEmpty()) break;

            JOptionPane.showMessageDialog(frame, "Model cannot be blank.");
        }

        // Get vehicle year
        int year;

        while (true) {
            try {
                String input = JOptionPane.showInputDialog(frame, "Enter year:");

                if (input == null) return;

                year = Integer.parseInt(input);

                if (year > 0) break;

                JOptionPane.showMessageDialog(frame, "Year must be positive.");

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid year.");
            }
        }

        // Get vehicle price
        double price;

        while (true) {
            try {
                String input = JOptionPane.showInputDialog(frame, "Enter price:");

                if (input == null) return;

                price = Double.parseDouble(input);

                if (Double.isFinite(price) && price >= 0) break;

                JOptionPane.showMessageDialog(frame, "Price must be a valid non-negative number.");

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid price.");
            }
        }

        // Get vehicle color
        while (true) {
            color = JOptionPane.showInputDialog(frame, "Enter color:");

            if (color == null) return;

            if (!color.trim().isEmpty()) break;

            JOptionPane.showMessageDialog(frame, "Color cannot be blank.");
        }

        // Get vehicle mileage
        int mileage;

        while (true) {
            try {
                String input = JOptionPane.showInputDialog(frame, "Enter mileage:");

                if (input == null) return;

                mileage = Integer.parseInt(input);

                if (mileage >= 0) break;

                JOptionPane.showMessageDialog(frame, "Mileage cannot be negative.");

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, "Please enter valid mileage.");
            }
        }

        Car car = new Car(make, model, year, price, color, mileage);

        dealership.addCar(car);

        JOptionPane.showMessageDialog(frame, "Vehicle added successfully!");

        showInventory();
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

        String make;
        String model;
        String color;

        // Get vehicle make
        while (true) {
            make = JOptionPane.showInputDialog(
                    frame, "Enter make:", car.getMake()
            );

            if (make == null) return;

            if (!make.trim().isEmpty()) break;

            JOptionPane.showMessageDialog(frame, "Make cannot be blank.");
        }

        // Get vehicle model
        while (true) {
            model = JOptionPane.showInputDialog(
                    frame, "Enter model:", car.getModel()
            );

            if (model == null) return;

            if (!model.trim().isEmpty()) break;

            JOptionPane.showMessageDialog(frame, "Model cannot be blank.");
        }

        // Get vehicle year
        int year;

        while (true) {
            try {
                String input = JOptionPane.showInputDialog(
                        frame, "Enter year:", car.getYear()
                );

                if (input == null) return;

                year = Integer.parseInt(input);

                if (year > 0) break;

                JOptionPane.showMessageDialog(frame, "Year must be positive.");

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid year.");
            }
        }

        // Get vehicle price
        double price;

        while (true) {
            try {
                String input = JOptionPane.showInputDialog(
                        frame, "Enter price:", car.getPrice()
                );

                if (input == null) return;

                price = Double.parseDouble(input);

                if (Double.isFinite(price) && price >= 0) break;

                JOptionPane.showMessageDialog(
                        frame, "Price must be a valid non-negative number."
                );

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid price.");
            }
        }

        // Get vehicle color
        while (true) {
            color = JOptionPane.showInputDialog(
                    frame, "Enter color:", car.getColor()
            );

            if (color == null) return;

            if (!color.trim().isEmpty()) break;

            JOptionPane.showMessageDialog(frame, "Color cannot be blank.");
        }

        // Get vehicle mileage
        int mileage;

        while (true) {
            try {
                String input = JOptionPane.showInputDialog(
                        frame, "Enter mileage:", car.getMileage()
                );

                if (input == null) return;

                mileage = Integer.parseInt(input);

                if (mileage >= 0) break;

                JOptionPane.showMessageDialog(
                        frame, "Mileage cannot be negative."
                );

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, "Please enter valid mileage.");
            }
        }

        // Update vehicle information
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

    private void viewVehicleDetails(JTable table) {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Please select a vehicle first."
            );
            return;
        }

        Car car = dealership.getInventory().get(selectedRow);

        String details = "Make: " + car.getMake() +
                "\nModel: " + car.getModel() +
                "\nYear: " + car.getYear() +
                "\nPrice: $" + car.getPrice() +
                "\nColor: " + car.getColor() +
                "\nMileage: " + car.getMileage() +
                "\nAvailable: " + car.isAvailable();
        details += "\n\nInterested Customers:\n";

        boolean foundCustomer = false;

        for (Customer customer : dealership.getCustomerQueue()) {

            if (customer.getVehicleInterestedIn().equalsIgnoreCase(
                    car.getMake() + " " + car.getModel())) {

                details += "- " + customer.getName() + "\n";
                foundCustomer = true;
            }
        }

        if (!foundCustomer) {
            details += "No customers currently interested in this vehicle.";
        }

        JOptionPane.showMessageDialog(
                frame,
                details,
                "Vehicle Details",
                JOptionPane.INFORMATION_MESSAGE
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

        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 10, 10));

        JButton addButton = new JButton("Add Vehicle");
        JButton removeButton = new JButton("Remove Vehicle");
        JButton viewButton = new JButton("View Selected Car");
        JButton editButton = new JButton("Edit Vehicle");
        JButton detailsButton = new JButton("View Vehicle Details");
        JButton purchaseButton = new JButton("Purchase Vehicle");

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(editButton);
        buttonPanel.add(detailsButton);
        buttonPanel.add(purchaseButton);

        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addVehicle());
        removeButton.addActionListener(e -> removeVehicle(inventoryTable));
        viewButton.addActionListener(e -> viewSelectedCar(inventoryTable));
        editButton.addActionListener(e -> editVehicle(inventoryTable));
        detailsButton.addActionListener(e -> viewVehicleDetails(inventoryTable));
        purchaseButton.addActionListener(e -> purchaseSelectedVehicle(inventoryTable));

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

        JPanel managementPanel = new JPanel();
        JPanel waitingListPanel = new JPanel();

        JButton addButton = new JButton("Add Customer");
        JButton serveButton = new JButton("Serve Next Customer");
        JButton editButton = new JButton("Edit Customer");
        JButton detailsButton = new JButton("View Customer Details");

        managementPanel.add(addButton);
        managementPanel.add(editButton);
        managementPanel.add(detailsButton);

        waitingListPanel.add(serveButton);

        contentPanel.add(title, BorderLayout.NORTH);
        contentPanel.add(new JScrollPane(customerList), BorderLayout.CENTER);

        JPanel buttonContainer = new JPanel(new GridLayout(2, 1));

        buttonContainer.add(managementPanel);
        buttonContainer.add(waitingListPanel);

        contentPanel.add(buttonContainer, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addCustomer());

        serveButton.addActionListener(e -> {
            dealership.serveNextCustomer();
            showCustomers();
        });

        editButton.addActionListener(e -> editCustomer(customerList));

        detailsButton.addActionListener(e -> viewCustomerDetails(customerList));

        contentPanel.revalidate();
        contentPanel.repaint();
    }


    private void addCustomer() {

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 8, 8));

        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField streetField = new JTextField();
        JTextField cityField = new JTextField();
        JTextField stateField = new JTextField();
        JTextField zipField = new JTextField();
        JTextArea reasonField = new JTextArea(3, 20);
        reasonField.setLineWrap(true);
        reasonField.setWrapStyleWord(true);
        JTextField vehicleField = new JTextField();

        formPanel.add(new JLabel("First Name:"));
        formPanel.add(firstNameField);

        formPanel.add(new JLabel("Last Name:"));
        formPanel.add(lastNameField);

        formPanel.add(new JLabel("Phone Number:"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Email Address:"));
        formPanel.add(emailField);

        formPanel.add(new JLabel("Street Address:"));
        formPanel.add(streetField);

        formPanel.add(new JLabel("City:"));
        formPanel.add(cityField);

        formPanel.add(new JLabel("State:"));
        formPanel.add(stateField);

        formPanel.add(new JLabel("ZIP Code:"));
        formPanel.add(zipField);

        formPanel.add(new JLabel("Reason for Visit:"));
        JScrollPane reasonScrollPane = new JScrollPane(reasonField);
        reasonScrollPane.setPreferredSize(new Dimension(200, 60));
        formPanel.add(reasonScrollPane);

        formPanel.add(new JLabel("Vehicle Interested In:"));
        formPanel.add(vehicleField);

        int result = JOptionPane.showConfirmDialog(
                frame,
                formPanel,
                "Customer Registration",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String street = streetField.getText().trim();
        String city = cityField.getText().trim();
        String state = stateField.getText().trim();
        String zip = zipField.getText().trim();
        String reason = reasonField.getText().trim();
        String vehicle = vehicleField.getText().trim();

        if (firstName.isEmpty() || lastName.isEmpty() ||
                phone.isEmpty() || email.isEmpty() ||
                street.isEmpty() || city.isEmpty() ||
                state.isEmpty() || zip.isEmpty() ||
                reason.isEmpty() || vehicle.isEmpty()) {

            JOptionPane.showMessageDialog(
                    frame,
                    "Please fill in all customer information."
            );
            return;
        }

        Customer customer = new Customer(
                firstName, lastName, phone, email,
                street, city, state, zip, reason, vehicle
        );

        dealership.addCustomer(customer);

        JOptionPane.showMessageDialog(
                frame,
                "Customer registered successfully!"
        );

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

        JPanel formPanel = new JPanel(new GridLayout(10, 2, 8, 8));

        JTextField firstNameField = new JTextField(customer.getFirstName());
        JTextField lastNameField = new JTextField(customer.getLastName());
        JTextField phoneField = new JTextField(customer.getPhoneNumber());
        JTextField emailField = new JTextField(customer.getEmail());
        JTextField streetField = new JTextField(customer.getStreetAddress());
        JTextField cityField = new JTextField(customer.getCity());
        JTextField stateField = new JTextField(customer.getState());
        JTextField zipField = new JTextField(customer.getZipCode());
        JTextArea reasonField = new JTextArea(customer.getReasonForVisit(), 3, 20);
        reasonField.setLineWrap(true);
        reasonField.setWrapStyleWord(true);
        JTextField vehicleField = new JTextField(customer.getVehicleInterestedIn());

        formPanel.add(new JLabel("First Name:"));
        formPanel.add(firstNameField);

        formPanel.add(new JLabel("Last Name:"));
        formPanel.add(lastNameField);

        formPanel.add(new JLabel("Phone Number:"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Email Address:"));
        formPanel.add(emailField);

        formPanel.add(new JLabel("Street Address:"));
        formPanel.add(streetField);

        formPanel.add(new JLabel("City:"));
        formPanel.add(cityField);

        formPanel.add(new JLabel("State:"));
        formPanel.add(stateField);

        formPanel.add(new JLabel("ZIP Code:"));
        formPanel.add(zipField);

        formPanel.add(new JLabel("Reason for Visit:"));
        formPanel.add(new JScrollPane(reasonField));

        formPanel.add(new JLabel("Vehicle Interested In:"));
        formPanel.add(vehicleField);

        int result = JOptionPane.showConfirmDialog(
                frame,
                formPanel,
                "Edit Customer Information",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String street = streetField.getText().trim();
        String city = cityField.getText().trim();
        String state = stateField.getText().trim();
        String zip = zipField.getText().trim();
        String reason = reasonField.getText().trim();
        String vehicle = vehicleField.getText().trim();

        if (firstName.isEmpty() || lastName.isEmpty() ||
                phone.isEmpty() || email.isEmpty() ||
                street.isEmpty() || city.isEmpty() ||
                state.isEmpty() || zip.isEmpty() ||
                reason.isEmpty() || vehicle.isEmpty()) {

            JOptionPane.showMessageDialog(
                    frame,
                    "Please fill in all customer information."
            );
            return;
        }

        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        customer.setPhoneNumber(phone);
        customer.setEmail(email);
        customer.setStreetAddress(street);
        customer.setCity(city);
        customer.setState(state);
        customer.setZipCode(zip);
        customer.setReasonForVisit(reason);
        customer.setVehicleInterestedIn(vehicle);

        JOptionPane.showMessageDialog(
                frame,
                "Customer updated successfully!"
        );

        showCustomers();
    }

    private void viewCustomerDetails(JList<String> customerList) {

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

        String details = "Full Name: " + customer.getName() +
                "\nPhone Number: " + customer.getPhoneNumber() +
                "\nEmail: " + customer.getEmail() +
                "\nStreet Address: " + customer.getStreetAddress() +
                "\nCity: " + customer.getCity() +
                "\nState: " + customer.getState() +
                "\nZIP Code: " + customer.getZipCode() +
                "\nReason for Visit: " + customer.getReasonForVisit() +
                "\nVehicle Interested In: " + customer.getVehicleInterestedIn();

        JOptionPane.showMessageDialog(
                frame,
                details,
                "Customer Details",
                JOptionPane.INFORMATION_MESSAGE
        );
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

    private void showPurchaseHistory() {

        contentPanel.removeAll();

        JLabel title = new JLabel(
                "Purchase History",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 20));

        String[] columns = {
                "Customer",
                "Make",
                "Model",
                "Year",
                "Purchase Price",
                "Purchase Date"
        };

        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);

        for (Purchase purchase : dealership.getPurchaseHistory()) {

            Object[] row = {
                    purchase.getCustomerName(),
                    purchase.getCarMake(),
                    purchase.getCarModel(),
                    purchase.getCarYear(),
                    purchase.getPurchasePrice(),
                    purchase.getPurchaseDate()
            };

            tableModel.addRow(row);
        }

        JTable purchaseTable = new JTable(tableModel);

        contentPanel.add(title, BorderLayout.NORTH);
        contentPanel.add(new JScrollPane(purchaseTable), BorderLayout.CENTER);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void purchaseSelectedVehicle(JTable table) {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Please select a vehicle first."
            );
            return;
        }

        Car car = dealership.getInventory().get(selectedRow);

        if (!car.isAvailable()) {
            JOptionPane.showMessageDialog(
                    frame,
                    "This vehicle has already been sold."
            );
            return;
        }

        if (dealership.getCustomerQueue().isEmpty()) {
            JOptionPane.showMessageDialog(
                    frame,
                    "There are no customers in the waiting list."
            );
            return;
        }

        Customer[] customers = dealership.getCustomerQueue().toArray(
                new Customer[0]
        );

        Customer selectedCustomer = (Customer) JOptionPane.showInputDialog(
                frame,
                "Select the customer purchasing this vehicle:",
                "Select Customer",
                JOptionPane.QUESTION_MESSAGE,
                null,
                customers,
                customers[0]
        );

        if (selectedCustomer == null) {
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
                frame,
                "Customer: " + selectedCustomer.getName() +
                        "\nInterested in: " + selectedCustomer.getVehicleInterestedIn() +
                        "\n\nVehicle being purchased: " +
                        car.getYear() + " " + car.getMake() + " " + car.getModel() +
                        "\nPurchase Price: $" + car.getPrice() +
                        "\n\nDo you want to confirm this purchase?",
                "Confirm Purchase",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        boolean successful = dealership.purchaseVehicle(car, selectedCustomer);

        if (successful) {

            JOptionPane.showMessageDialog(
                    frame,
                    "Purchase completed successfully!"
            );

            dealership.savePurchaseHistory();
            dealership.saveCars();
            dealership.saveCustomers();

            showInventory();

        } else {

            JOptionPane.showMessageDialog(
                    frame,
                    "Purchase could not be completed."
            );
        }
    }


    public static void main(String[] args) {
        new GUI();
    }
}
