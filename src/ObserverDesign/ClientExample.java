package ObserverDesign;

public class ClientExample {

    public static void main(String[] args) {

        ConcreteObservable channel = new ConcreteObservable("Code With Harry");
        ConcreteObserver subscriber1 = new ConcreteObserver("Jatin", channel);
        ConcreteObserver subscriber2 = new ConcreteObserver("Honey", channel);
        ConcreteObserver subscriber3 = new ConcreteObserver("Ben", channel);

        channel.add(subscriber1);
        channel.add(subscriber2);
        channel.add(subscriber3);

        channel.setStatus("Java Spring Boot Course New Video no 12 Uploaded");
        channel.remove(subscriber2);
        channel.setStatus("Java Spring Boot Course New Video no 13 Uploaded");



    }
}
