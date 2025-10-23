package m7.hm.Command;

public class TempUpCommand implements ICommand {
    private final Thermostat thermostat;
    private final int delta;
    private int prevTemp;
    private boolean executed = false;

    public TempUpCommand(Thermostat thermostat, int delta) {
        this.thermostat = thermostat;
        this.delta = delta;
    }

    @Override
    public void execute() {
        prevTemp = thermostat.getTemperature();
        thermostat.increase(delta);
        executed = true;
    }

    @Override
    public void undo() {
        if (!executed) {
            System.out.println("Undo failed: TempUpCommand was not executed yet for " + thermostat.getName());
            return;
        }
        thermostat.setTemperature(prevTemp);
        executed = false;
    }

    @Override
    public String getName() {
        return "TempUp(" + thermostat.getName() + ", +" + delta + ")";
    }
}