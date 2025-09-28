import java.util.ArrayList;
import java.util.List;

public class DeviceGroup implements Device {
    private final int id;
    private final String name;
    private final List<Device> devices = new ArrayList<>();
    public DeviceGroup(int id, String name) { this.id = id; this.name = name; }
    public void addDevice(Device d) { devices.add(d); }
    public void removeDevice(Device d) { devices.remove(d); }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return "GROUP"; }
    public String getState() {
        StringBuilder sb = new StringBuilder();
        for (Device d : devices) sb.append(d.getName()).append("=").append(d.getState()).append("; ");
        return sb.toString();
    }
    public void turnOn() { devices.forEach(Device::turnOn); }
    public void turnOff() { devices.forEach(Device::turnOff); }
}
