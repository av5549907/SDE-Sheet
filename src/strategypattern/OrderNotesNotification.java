package strategypattern;

public class OrderNotesNotification implements BillNotification
{
    @Override
    public void processNotification(Notification notification) {
        System.out.println("Order notes is processing...........................");
        System.out.println(notification.getNotes());
    }
}
