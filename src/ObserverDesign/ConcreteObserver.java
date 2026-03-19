package ObserverDesign;

public class ConcreteObserver implements IObserver{

    private String observerName;
    private ConcreteObservable cob;
    public ConcreteObserver(String name, ConcreteObservable cob){
        this.observerName = name;
        this.cob = cob;
    }
    public String getObserverName(){
        return observerName;
    }
    @Override
    public void update(String status) {
        String statusUpdate = cob.getStatus();
        System.out.println("Hi " + this.observerName + ", New Notification has been received from channel -> " + cob.getNameofObservable() + " -> " + statusUpdate );
    }
}
