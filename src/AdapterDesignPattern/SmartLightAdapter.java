package AdapterDesignPattern;

public class SmartLightAdapter implements SmartDeviceHome{

    private final SmartLight smartLight = new SmartLight();

    @Override
    public void turnOn() {
        smartLight.lightonViaRemote();
    }

    @Override
    public void turnoff() {
        smartLight.lightOffViaRemote();
    }
}
