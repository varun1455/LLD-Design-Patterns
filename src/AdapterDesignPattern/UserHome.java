package AdapterDesignPattern;

public class UserHome {
    public static void main(String[] args) {

        SmartDeviceHome smartairConditioner = new SmartAirConditionerAdapter();
        SmartDeviceHome smartLight = new SmartLightAdapter();

        smartairConditioner.turnOn();
        smartLight.turnoff();


    }
}
