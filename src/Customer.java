public class Customer {

    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private String streetAddress;
    private String city;
    private String state;
    private String zipCode;
    private String reasonForVisit;
    private String vehicleInterestedIn;

    public Customer(String firstName, String lastName, String phoneNumber,
                    String email, String streetAddress, String city,
                    String state, String zipCode, String reasonForVisit,
                    String vehicleInterestedIn) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.streetAddress = streetAddress;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.reasonForVisit = reasonForVisit;
        this.vehicleInterestedIn = vehicleInterestedIn;
    }

    public String getName() {
        return firstName + " " + lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getZipCode() {
        return zipCode;
    }

    public String getReasonForVisit() {
        return reasonForVisit;
    }

    public String getVehicleInterestedIn() {
        return vehicleInterestedIn;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public void setReasonForVisit(String reasonForVisit) {
        this.reasonForVisit = reasonForVisit;
    }

    public void setVehicleInterestedIn(String vehicleInterestedIn) {
        this.vehicleInterestedIn = vehicleInterestedIn;
    }

    @Override
    public String toString() {
        return "Customer: " + getName() +
                " | Reason for visit: " + reasonForVisit +
                " | Interested in: " + vehicleInterestedIn;
    }
}
