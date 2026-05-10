public abstract class SmartDevice {

    private String deviceName;
    private boolean isOn;

    public SmartDevice(String deviceName,boolean isOn){
        this.deviceName=deviceName;
        this.isOn=isOn;
    }

    public String getDeviceName(){
        return deviceName;
    }

    public boolean getIsOn(){
        return isOn;
    }

    public abstract void performAction();
}
