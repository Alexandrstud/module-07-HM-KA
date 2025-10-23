package m7.hm.Command;

public class Light {
    private final String name;
    private boolean on;

    public Light(String name) {
        this.name = name;
        this.on = false;
    }

    public void on() {
        if (!on) {
            on = true;
            System.out.println(name + ": Light is ON");
        } else {
            System.out.println(name + ": Light was already ON");
        }
    }

    public void off() {
        if (on) {
            on = false;
            System.out.println(name + ": Light is OFF");
        } else {
            System.out.println(name + ": Light was already OFF");
        }
    }

    public boolean isOn() {
        return on;
    }

    public String getName() {
        return name;
    }
}