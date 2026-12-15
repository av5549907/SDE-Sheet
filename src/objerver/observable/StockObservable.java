package objerver.observable;

import objerver.observer.Observer;

import java.util.List;

public interface StockObservable {
    public void add(Observer observer);
    public void remove(Observer observer);
    public void notifyObs();
    public void setStock(int stockCount);
}
