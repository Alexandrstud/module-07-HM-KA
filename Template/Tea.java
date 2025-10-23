package m7.hm.Template;

import java.util.Scanner;

public class Tea extends Beverage {

    public Tea(String name, Scanner scanner) {
        super(name, scanner);
    }

    @Override
    protected void brewOrSteep() {
        System.out.println(name + ": Steeping the tea");
    }

    @Override
    protected void addCondiments() {
        System.out.println(name + ": Adding lemon");
    }
}