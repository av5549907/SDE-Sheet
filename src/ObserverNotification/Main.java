package ObserverNotification;

import ObserverNotification.Obervable.ToffeeObservable;
import ObserverNotification.observer.MobileObserver;
import ObserverNotification.observer.Observer;

public class Main {
    public static void main(String[] args) {
        ToffeeObservable toffeeObservable=new ToffeeObservable();
        Observer mb1=new MobileObserver("7703845261","stock added and notified to",toffeeObservable);
        Observer mb2=new MobileObserver("7703845262","stock added and notified to",toffeeObservable);
        MobileObserver mb3=new MobileObserver("7703845263","stock added and notified to",toffeeObservable);
        MobileObserver mb4=new MobileObserver("7703845264","stock added and notified to",toffeeObservable);
        toffeeObservable.add(mb1);
        toffeeObservable.add(mb2);
        toffeeObservable.add(mb3);
        toffeeObservable.add(mb4);
        toffeeObservable.setStock(10);
        toffeeObservable.setStock(0);
//        toffeeObservable.setStock(100);

    }
}
