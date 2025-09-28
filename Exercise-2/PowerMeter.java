public class PowerMeter implements Device {
    private final Device device;
    private double energyConsumed = 0;

    public PowerMeter(Device device) { this.device = device; }

    public int getId() { return device.getId(); }
    public String getName() { return device.getName(); }
    public String getType() { return device.getType(); }
    public String getState() { return device.getState() + " (Energy=" + energyConsumed + "W)"; }

    public void turnOn() { device.turnOn(); energyConsumed += 5; }
    public void turnOff() { device.turnOff(); energyConsumed += 1; }
}
