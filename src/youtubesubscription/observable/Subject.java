package youtubesubscription.observable;

import youtubesubscription.Observer.Subscriber;

public interface Subject {
    public  void subscribe(Subscriber notification);
    public  void unsubscribe(Subscriber notification);
    public void notifyUpdates();
    public void uploadVideo(String videoUrl);
}
