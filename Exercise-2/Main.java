import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
       // LoggerConfig.setup();
        SmartHomeHub hub = SmartHomeHub.getInstance();
        Scanner scanner = new Scanner(System.in);

        // Add example devices
        hub.registerDevice(SmartHomeHub.createDevice("LIGHT", 1));
        hub.registerDevice(SmartHomeHub.createDevice("THERMOSTAT", 2));
        hub.registerDevice(SmartHomeHub.createDevice("DOOR_LOCK", 3));

        System.out.println("Smart Home System started. Type 'help' for commands.");
        boolean exit = false;

        while (!exit) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            String[] parts = input.split("\\s+", 2);
            String cmd = parts[0].toLowerCase();
            String arg = parts.length > 1 ? parts[1] : "";

            switch (cmd) {
                case "help":
                    System.out.println("Commands: help, status, turnOn <id>, turnOff <id>, setTemp <id> <temp>, exit");
                    break;
                case "status":
                    hub.printStatus();
                    break;
                case "turnon":
                    hub.turnOn(arg);
                    break;
                case "turnoff":
                    hub.turnOff(arg);
                    break;
                case "settemp":
                    hub.setTemperature(arg);
                    break;
                case "exit":
                    exit = true;
                    break;
                default:
                    System.out.println("Unknown command");
            }
        }
        System.out.println("Exiting Smart Home System...");
        scanner.close();
    }
}
