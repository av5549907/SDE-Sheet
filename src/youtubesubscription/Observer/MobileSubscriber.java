package youtubesubscription.Observer;

import youtubesubscription.observable.Subject;

public class MobileSubscriber implements Subscriber {

    String mobileNumber;
    Subject subscriber;

    public MobileSubscriber(String mobileNumber, Subject subscriber) {
        this.mobileNumber = mobileNumber;
        this.subscriber = subscriber;
    }

    @Override
    public void sendNotification() {
        notifySubscriber();
    }
    
    public  void notifySubscriber(){
        System.out.println("Notification sent to : "+mobileNumber);
    }
}
