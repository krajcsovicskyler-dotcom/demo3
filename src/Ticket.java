
public class Ticket {
    private OrderInfo info;
    private String type;           
    private String equipmentText;  
    private String work;
    private String status = "Incomplete";

    public Ticket(int number, OrderInfo info, String type, String equipmentText, String work) {
        this.info = info;
        this.type = type;
        this.equipmentText = equipmentText;
        this.work = work;
        info.setOrderID(number);
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDetails() {
        return "Order #" + info.getOrderID() + "\nOrdered: " + info.getDate()
                + "\nDue: " + info.getDueDate()
                + "\nSalesperson: " + info.getSalesPerson()
                + "\nPhone: " + info.getCustomerPhoneNumber()
                + "\nWork: " + work + "\n\n" + equipmentText
                + "\n\nStatus: " + status;
    }

    // shows in the list
    public String toString() {
        return "#" + info.getOrderID() + "  " + type + "  Due " + info.getDueDate() + "  " + status;
    }
}
