package AdapterDesignPattern;

public class SmartAirConditionerAdapter implements SmartDeviceHome{

    private final SmartAirConditioner airConditioner = new SmartAirConditioner();

    @Override
    public void turnOn() {
        airConditioner.connectWithMobile();
        airConditioner.decreaseTemp(5.7);
    }

    @Override
    public void turnoff() {
        airConditioner.stopCooling();
        airConditioner.disconnectWithMobile();
    }
}
