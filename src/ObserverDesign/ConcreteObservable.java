package ObserverDesign;

import java.util.ArrayList;
import java.util.List;

public class ConcreteObservable implements IObservable{

    private  final List<IObserver> observers = new ArrayList<>();
    private String status;
    private final String observableName;

    public ConcreteObservable(String name){
        this.observableName = name;
    }
    public String getNameofObservable(){
        return observableName;
    }

    public void setStatus(String newStatus){
        this.status = newStatus;
        sendNotification();
    }

    public String getStatus(){
        return status;
    }

    @Override
    public void add(IObserver o) {
        if(!observers.contains(o)){
            observers.add(o);
            System.out.println(o.getObserverName() + " has been added to observers list");
        }
    }

    @Override
    public void remove(IObserver o) {
        if(observers.contains(o)){
            observers.remove(o);
            System.out.println(o.getObserverName() + " is removed from observers list");
        }else{
            System.out.println(o.getObserverName() + " is not in Observer list");
        }

    }

    @Override
    public void sendNotification() {

        for(IObserver observer : observers){
            observer.update(status);
        }

    }
}
