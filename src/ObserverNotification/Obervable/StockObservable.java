package ObserverNotification.Obervable;


import ObserverNotification.observer.Observer;

public interface StockObservable {
    public void add(Observer observer);

    public void remove(Observer observer);

    public void notifyStock();

    public void setStock(int stockCount);
}