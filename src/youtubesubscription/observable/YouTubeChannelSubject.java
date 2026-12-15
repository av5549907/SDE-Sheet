package youtubesubscription.observable;

import youtubesubscription.Observer.Subscriber;

import java.util.ArrayList;
import java.util.List;

public class YouTubeChannelSubject implements Subject {
    List<Subscriber> notifications=new ArrayList<>();
    @Override
    public void subscribe(Subscriber notification) {
        notifications.add(notification);
    }

    @Override
    public void unsubscribe(Subscriber notification) {
       notifications.remove(notification);
    }

    @Override
    public void notifyUpdates() {
         for(Subscriber notification: notifications){
             notification.sendNotification();
         }
    }

    @Override
    public void uploadVideo(String videoUrl) {
          notifyUpdates();
    }
    
}
