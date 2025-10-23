package m7.hm.Command;

public class TVOnCommand implements ICommand {
    private final TV tv;
    private boolean prevState;
    private boolean executed = false;

    public TVOnCommand(TV tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        prevState = tv.isOn();
        tv.on();
        executed = true;
    }

    @Override
    public void undo() {
        if (!executed) {
            System.out.println("Undo failed: TVOnCommand was not executed yet for " + tv.getName());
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
        return "TVOn(" + tv.getName() + ")";
    }
}