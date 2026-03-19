package ObserverDesign;

public interface IObserver {
    public void update(String status);
    public String getObserverName();
}
