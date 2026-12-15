package strategypattern;


public class BillingNotesNotification implements BillNotification
{
    @Override
    public void processNotification(Notification notification) {
        System.out.println("Bill notes is processing...........................");

        System.out.println(notification.getNotes());
    }
}
