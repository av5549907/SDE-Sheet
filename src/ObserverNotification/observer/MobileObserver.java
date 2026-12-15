package ObserverNotification.observer;

import ObserverNotification.Obervable.StockObservable;

public class MobileObserver implements Observer{

    String mobile;
    String message;
    StockObservable observable;

    public MobileObserver(String mobile, String message, StockObservable observable) {
        this.mobile = mobile;
        this.message = message;
        this.observable = observable;
    }
    @Override
    public void update() {
        sendMessage(mobile,message);
    }

    public  void sendMessage(String mobile,String message ){
        System.out.println(message+" "+mobile+" for "+observable);
    }
}
