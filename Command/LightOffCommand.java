package m7.hm.Command;

public class LightOffCommand implements ICommand {
    private final Light light;
    private boolean prevState;
    private boolean executed = false;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        prevState = light.isOn();
        light.off();
        executed = true;
    }

    @Override
    public void undo() {
        if (!executed) {
            System.out.println("Undo failed: LightOffCommand was not executed yet for " + light.getName());
            return;
        }
        if (prevState) {
            light.on();
        } else {
            light.off();
        }
        executed = false;
    }

    @Override
    public String getName() {
        return "LightOff(" + light.getName() + ")";
    }
}