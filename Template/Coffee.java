package m7.hm.Template;

import java.util.Locale;
import java.util.Scanner;

public class Coffee extends Beverage {
    private final Boolean presetWantsCondiments;

    public Coffee(String name, Boolean presetWantsCondiments, Scanner scanner) {
        super(name, scanner);
        this.presetWantsCondiments = presetWantsCondiments;
    }

    @Override
    protected void brewOrSteep() {
        System.out.println(name + ": Brewing the coffee");
    }

    @Override
    protected void addCondiments() {
        System.out.println(name + ": Adding milk and sugar");
    }

    @Override
    protected boolean customerWantsCondiments() {
        if (presetWantsCondiments != null) return presetWantsCondiments;
        return super.customerWantsCondiments();
    }
}