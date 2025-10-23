package m7.hm.Template;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HotChocolate extends Beverage {

    public HotChocolate(String name, Scanner scanner) {
        super(name, scanner);
    }

    @Override
    protected void brewOrSteep() {
        System.out.println(name + ": Mixing chocolate powder with hot water");
    }

    @Override
    protected void addCondiments() {
        System.out.println(name + ": Adding whipped cream");
    }

    @Override
    protected List<Runnable> getSteps() {
        List<Runnable> steps = new ArrayList<>();
        steps.add(this::boilWater);
        steps.add(this::brewOrSteep);
        steps.add(() -> {
            if (customerWantsCondiments()) {
                addCondiments();
            } else {
                System.out.println(name + ": Skipping condiments");
            }
        });
        steps.add(this::pourInCup);
        return steps;
    }

    @Override
    protected boolean customerWantsCondiments() {
        return true;
    }
}