public class SmartThermostat extends SmartDevice {

    private double temperature;

    public SmartThermostat(String deviceName,boolean isOn,double temperature){
        super(deviceName, isOn);
        this.temperature=temperature;
    }
    @Override
    public void performAction() {

    }
}
