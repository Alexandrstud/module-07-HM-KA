package m7.hm.Command;

public class TempDownCommand implements ICommand {
    private final Thermostat thermostat;
    private final int delta;
    private int prevTemp;
    private boolean executed = false;

    public TempDownCommand(Thermostat thermostat, int delta) {
        this.thermostat = thermostat;
        this.delta = delta;
    }

    @Override
    public void execute() {
        prevTemp = thermostat.getTemperature();
        thermostat.decrease(delta);
        executed = true;
    }

    @Override
    public void undo() {
        if (!executed) {
            System.out.println("Undo failed: TempDownCommand was not executed yet for " + thermostat.getName());
            return;
        }
        thermostat.setTemperature(prevTemp);
        executed = false;
    }

    @Override
    public String getName() {
        return "TempDown(" + thermostat.getName() + ", -" + delta + ")";
    }
}