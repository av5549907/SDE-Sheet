package strategypattern;

public class Main {
    public static void main(String[] args) {
        Notification notification1=new Notification("123","bill Notes","","bill created","adarsh");
        Notification notification2=new Notification("","Order Notes","456","order created","ballu");
        BillNotification billNotification=new BillingNotesNotification();
        billNotification.processNotification(notification1);
        BillNotification orderNotesNotification=new OrderNotesNotification();
        orderNotesNotification.processNotification(notification2);

    }
}
