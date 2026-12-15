package ObserverNotification.Obervable;


import ObserverNotification.observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class ToffeeObservable implements StockObservable{
    List<Observer> obs=new ArrayList<>();
    int count=0;


    @Override
    public void add(Observer observer) {
        obs.add(observer);
    }

    @Override
    public void remove(Observer observer) {
      obs.remove(observer);
    }

    @Override
    public void notifyStock() {
         for(Observer ob:obs){
             ob.update();
         }
    }

    @Override
    public void setStock(int stockCount) {
        if(count>0){
            notifyStock();
            return;
        }
        count=count+stockCount;
    }
}
