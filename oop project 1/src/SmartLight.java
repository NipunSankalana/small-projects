public class SmartLight extends SmartDevice {

    private int brightness;

    public SmartLight(String deviceName,boolean isOn, int brightness){
        super(deviceName,isOn);
        this.brightness=brightness;
    }
    public void performAction(){

    }
}
