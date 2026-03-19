package AdapterDesignPattern;

public class SmartAirConditioner {

    public void connectWithMobile(){
        System.out.println("AC turned on connected with Mobile");
    }

    public void disconnectWithMobile(){
        System.out.println("AC turned off and disconnected with Mobile");
    }

    public void decreaseTemp(double temp){
        System.out.println("AC Temperature decreases by " + temp);
    }

    public void increaseTemp(double temp){
        System.out.println("AC Temperature increases by " + temp);
    }

    public void stopCooling(){
        System.out.println("AC stops Cooling");
    }
}
