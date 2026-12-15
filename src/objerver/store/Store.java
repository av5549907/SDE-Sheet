package objerver.store;

import objerver.observable.IphoneStockObservable;
import objerver.observer.EmailNotificationObserver;
import objerver.observer.Observer;

public class Store {
    public static void main(String[] args) {
        IphoneStockObservable observable = new IphoneStockObservable();
        Observer obj1=new EmailNotificationObserver("xyz.com",observable);
        Observer obj2=new EmailNotificationObserver("abc.com",observable);
        Observer obj3=new EmailNotificationObserver("pqr.com",observable);
        observable.add(obj1);
        observable.add(obj2);
        observable.add(obj3);
//        observable.setStock(10);
//        observable.setStock(0);
        observable.setStock(100);
        observable.setStock(0);
//        observable.setStock(10);
    }
}
