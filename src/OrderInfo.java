import java.time.LocalDate;

public class OrderInfo {
    private String Date;
    private String DueDate;
    private String SalesPerson;
    private String CustomerPhoneNumber;
    private int OrderID;

    public String getDate() {
        return Date;
    }

    public void setDate(String Date) {
        LocalDate currentDate = LocalDate.now();
        this.Date = currentDate.toString();
    }

    public String getDueDate() {
        return DueDate;
    }

    public void setDueDate(String DueDate) {
        this.DueDate = DueDate;
    }

    public String getSalesPerson() {
        return SalesPerson;
    }

    public void setSalesPerson(String SalesPerson) {
        this.SalesPerson = SalesPerson;
    }

    public String getCustomerPhoneNumber() {
        return CustomerPhoneNumber;
    }

    public void setCustomerPhoneNumber(String CustomerPhoneNumber) {
        this.CustomerPhoneNumber = CustomerPhoneNumber;
    }

    public String getOrderID() {
        return String.format("%06d", OrderID);
    }

    //FIX
    public void setOrderID(int OrderID) {
        this.OrderID = OrderID;
    }

    public void displayOrderInfo() {
        System.out.println("Order Date: " + Date);
        System.out.println("Due Date: " + DueDate);
        System.out.println("Sales Person: " + SalesPerson);
        System.out.println("Customer Phone Number: " + CustomerPhoneNumber);
        System.out.println("Order ID: " + OrderID);
    }
}
