public class Customer {

    private String name;
    private String reasonForVisit;

    public Customer(String name, String reasonForVisit) {
        this.name = name;
        this.reasonForVisit = reasonForVisit;
    }

    public String getName() {
        return name;
    }

    public String getReasonForVisit() {
        return reasonForVisit;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setReasonForVisit(String reasonForVisit) {
        this.reasonForVisit = reasonForVisit;
    }

    @Override
    public String toString() {
        return "Customer: " + name +
                " | Reason for visit: " + reasonForVisit;
    }
}
