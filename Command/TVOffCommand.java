package m7.hm.Command;

public class TVOffCommand implements ICommand {
    private final TV tv;
    private boolean prevState;
    private boolean executed = false;

    public TVOffCommand(TV tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        prevState = tv.isOn();
        tv.off();
        executed = true;
    }

    @Override
    public void undo() {
        if (!executed) {
            System.out.println("Undo failed: TVOffCommand was not executed yet for " + tv.getName());
            return;
        }
        if (prevState) {
            tv.on();
        } else {
            tv.off();
        }
        executed = false;
    }

    @Override
    public String getName() {
        return "TVOff(" + tv.getName() + ")";
    }
}