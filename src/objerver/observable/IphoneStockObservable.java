package objerver.observable;

import objerver.observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class IphoneStockObservable implements StockObservable{
    List<Observer> observers=new ArrayList<>();
    int stock=0;
    @Override
    public void add(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void remove(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObs() {
      for(Observer obj: observers){
          obj.update();
      }
    }

    @Override
    public void setStock(int stockCount) {
         if(stock>0){
             notifyObs();
             return;
         }
         stock=stock+stockCount;
    }
}
