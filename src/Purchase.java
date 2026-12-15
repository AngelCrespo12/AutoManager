public class Purchase {

    private String customerName;
    private String carMake;
    private String carModel;
    private int carYear;
    private double purchasePrice;
    private String purchaseDate;

    public Purchase(String customerName, String carMake, String carModel,
                    int carYear, double purchasePrice, String purchaseDate) {

        this.customerName = customerName;
        this.carMake = carMake;
        this.carModel = carModel;
        this.carYear = carYear;
        this.purchasePrice = purchasePrice;
        this.purchaseDate = purchaseDate;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCarMake() {
        return carMake;
    }

    public String getCarModel() {
        return carModel;
    }

    public int getCarYear() {
        return carYear;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

}
