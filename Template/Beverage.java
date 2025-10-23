package m7.hm.Template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public abstract class Beverage {
    protected final String name;
    private Boolean forcedCondiments = null;
    protected final Scanner scanner; // может быть null — тогда интерактивность отключена

    protected Beverage(String name, Scanner scanner) {
        this.name = name;
        this.scanner = scanner;
    }

    public final void prepareRecipe() {
        List<Runnable> steps = getSteps();
        for (Runnable step : steps) {
            step.run();
        }
    }

    public final void prepareRecipe(boolean wantsCondiments) {
        this.forcedCondiments = wantsCondiments;
        prepareRecipe();
        this.forcedCondiments = null;
    }

    protected List<Runnable> getSteps() {
        List<Runnable> steps = new ArrayList<>();
        steps.add(this::boilWater);
        steps.add(this::brewOrSteep);
        steps.add(this::pourInCup);
        steps.add(() -> {
            if (customerWantsCondiments()) {
                addCondiments();
            } else {
                System.out.println(name + ": Skipping condiments");
            }
        });
        return steps;
    }

    protected abstract void brewOrSteep();
    protected abstract void addCondiments();

    protected void boilWater() {
        System.out.println(name + ": Boiling water");
    }

    protected void pourInCup() {
        System.out.println(name + ": Pouring into cup");
    }

    protected boolean customerWantsCondiments() {
        if (forcedCondiments != null) return forcedCondiments;
        if (scanner == null) {
            return false;
        }

        System.out.print(name + ": Would you like condiments? (y/n): ");
        while (true) {
            String input;
            try {
                input = scanner.nextLine();
            } catch (Exception e) {
                System.out.println(name + ": Input unavailable, defaulting to 'no'");
                return false;
            }
            if (input == null) {
                System.out.print("(please answer y/n): ");
                continue;
            }
            input = input.trim().toLowerCase(Locale.ROOT);
            if (input.equals("y") || input.equals("yes")) return true;
            if (input.equals("n") || input.equals("no")) return false;
            System.out.print("Invalid response. Please answer 'y' or 'n': ");
        }
    }

    public String getName() {
        return name;
    }
}