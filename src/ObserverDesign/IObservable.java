package ObserverDesign;

public interface IObservable {
    public void add(IObserver o);
    public void remove(IObserver o);
    public String getNameofObservable();
    public void sendNotification();
}
