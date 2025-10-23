package m7.hm.Command;

public class DoorCloseCommand implements ICommand {
    private final Door door;
    private boolean prevState;
    private boolean executed = false;

    public DoorCloseCommand(Door door) {
        this.door = door;
    }

    @Override
    public void execute() {
        prevState = door.isOpen();
        door.close();
        executed = true;
    }

    @Override
    public void undo() {
        if (!executed) {
            System.out.println("Undo failed: DoorCloseCommand was not executed yet for " + door.getName());
            return;
        }
        if (prevState) {
            door.open();
        } else {
            door.close();
        }
        executed = false;
    }

    @Override
    public String getName() {
        return "DoorClose(" + door.getName() + ")";
    }
}