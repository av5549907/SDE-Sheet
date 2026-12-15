package strategypattern;


public class Notification {
    private String billId;
    private String notes;
    private String orderId;
    private String action;
    private String user;

    public Notification(String billId, String notes, String orderId, String action, String user) {
        this.billId = billId;
        this.notes = notes;
        this.orderId = orderId;
        this.action = action;
        this.user = user;
    }

    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }
}
