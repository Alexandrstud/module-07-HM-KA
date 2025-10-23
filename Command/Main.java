package m7.hm.Command;

public class Main {
    public static void main(String[] args) {
        Light livingRoomLight = new Light("LivingRoom");
        Door frontDoor = new Door("FrontDoor");
        Thermostat thermostat = new Thermostat("MainThermostat", 20);
        TV livingTv = new TV("LivingRoomTV");

        CommandInvoker invoker = new CommandInvoker(5);

        ICommand lightOn = new LightOnCommand(livingRoomLight);
        ICommand lightOff = new LightOffCommand(livingRoomLight);
        ICommand doorOpen = new DoorOpenCommand(frontDoor);
        ICommand doorClose = new DoorCloseCommand(frontDoor);
        ICommand tempUp = new TempUpCommand(thermostat, 3);
        ICommand tempDown = new TempDownCommand(thermostat, 2);
        ICommand tvOn = new TVOnCommand(livingTv);
        ICommand tvOff = new TVOffCommand(livingTv);

        invoker.executeCommand(lightOn);
        invoker.executeCommand(doorOpen);
        invoker.executeCommand(tempUp);
        invoker.executeCommand(tvOn);
        invoker.executeCommand(lightOff);

        System.out.println("--- History size: " + invoker.historySize() + " ---");

        invoker.executeCommand(tempDown);
        invoker.executeCommand(doorClose);

        System.out.println("--- History size after more commands: " + invoker.historySize() + " ---");

        invoker.undoLast();

        invoker.undoLast(3);

        invoker.undoLast(10);

        System.out.println("\n--- Direct undo of unexecuted command (should be handled) ---");
        ICommand unexecuted = new LightOnCommand(new Light("UnexecutedLight"));
        unexecuted.undo();

        System.out.println("\n--- Demo finished ---");
    }
}