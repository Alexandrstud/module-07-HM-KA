package m7.hm.Command;

public class Thermostat {
    private final String name;
    private int temperature;

    public Thermostat(String name, int initialTemp) {
        this.name = name;
        this.temperature = initialTemp;
    }

    public void setTemperature(int temp) {
        System.out.println(name + ": Temperature set from " + temperature + " to " + temp);
        this.temperature = temp;
    }

    public void increase(int delta) {
        int old = temperature;
        temperature += delta;
        System.out.println(name + ": Temperature increased from " + old + " to " + temperature);
    }

    public void decrease(int delta) {
        int old = temperature;
        temperature -= delta;
        System.out.println(name + ": Temperature decreased from " + old + " to " + temperature);
    }

    public int getTemperature() {
        return temperature;
    }

    public String getName() {
        return name;
    }
}