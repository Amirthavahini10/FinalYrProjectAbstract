import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

interface Device {
    int getId();

    String getName();

    String getType();

    String getState();

    void turnOn();

    void turnOff();
}

class Light implements Device {
    private final int id;
    private boolean on = false;

    public Light(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return "Light " + id;
    }

    public String getType() {
        return "LIGHT";
    }

    public String getState() {
        return on ? "ON" : "OFF";
    }

    public void turnOn() {
        on = true;
    }

    public void turnOff() {
        on = false;
    }
}

class Thermostat implements Device {
    private final int id;
    private double temp = 22;
    private boolean on = false;

    public Thermostat(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return "Thermostat " + id;
    }

    public String getType() {
        return "THERMOSTAT";
    }

    public String getState() {
        return on ? "ON temp=" + temp : "OFF";
    }

    public void turnOn() {
        on = true;
    }

    public void turnOff() {
        on = false;
    }

    public void setTemperature(double t) {
        temp = t;
    }
}

class DoorLock implements Device {
    private final int id;
    private boolean locked = true;

    public DoorLock(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return "DoorLock " + id;
    }

    public String getType() {
        return "DOOR_LOCK";
    }

    public String getState() {
        return locked ? "LOCKED" : "UNLOCKED";
    }

    public void turnOn() {
        locked = false;
    }

    public void turnOff() {
        locked = true;
    }
}

public class SmartHomeHub {
    private static final Logger LOGGER = Logger.getLogger(SmartHomeHub.class.getName());
    private final Map<Integer, Device> devices = new ConcurrentHashMap<>();
    private static final SmartHomeHub INSTANCE = new SmartHomeHub();

    private SmartHomeHub() {
    }

    public static SmartHomeHub getInstance() {
        return INSTANCE;
    }

    public void registerDevice(Device d) {
        devices.put(d.getId(), d);
    }

    public void printStatus() {
        if (devices.isEmpty())
            System.out.println("No devices");
        else
            devices.values().forEach(d -> System.out.println(d.getName() + ": " + d.getState()));
    }

    public void turnOn(String arg) {
        Device d = devices.get(Integer.parseInt(arg));
        if (d != null)
            d.turnOn();
    }

    public void turnOff(String arg) {
        Device d = devices.get(Integer.parseInt(arg));
        if (d != null)
            d.turnOff();
    }

    public void setTemperature(String arg) {
        String[] p = arg.split("\\s+");
        Device d = devices.get(Integer.parseInt(p[0]));
        if (d instanceof Thermostat)
            ((Thermostat) d).setTemperature(Double.parseDouble(p[1]));
    }

    public static Device createDevice(String type, int id) {
        switch (type.toUpperCase()) {
            case "LIGHT":
                return new Light(id);
            case "THERMOSTAT":
                return new Thermostat(id);
            case "DOOR_LOCK":
                return new DoorLock(id);
            default:
                throw new IllegalArgumentException("Unknown type");
        }
    }
}
