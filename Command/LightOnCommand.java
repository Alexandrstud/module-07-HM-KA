package m7.hm.Command;

public class LightOnCommand implements ICommand {
    private final Light light;
    private boolean prevState;
    private boolean executed = false;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        prevState = light.isOn();
        light.on();
        executed = true;
    }

    @Override
    public void undo() {
        if (!executed) {
            System.out.println("Undo failed: LightOnCommand was not executed yet for " + light.getName());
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
        return "LightOn(" + light.getName() + ")";
    }
}