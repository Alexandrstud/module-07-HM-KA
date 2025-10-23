package m7.hm.Command;

public class TV {
    private final String name;
    private boolean on;

    public TV(String name) {
        this.name = name;
        this.on = false;
    }

    public void on() {
        if (!on) {
            on = true;
            System.out.println(name + ": TV is ON");
        } else {
            System.out.println(name + ": TV was already ON");
        }
    }

    public void off() {
        if (on) {
            on = false;
            System.out.println(name + ": TV is OFF");
        } else {
            System.out.println(name + ": TV was already OFF");
        }
    }

    public boolean isOn() {
        return on;
    }

    public String getName() {
        return name;
    }
}