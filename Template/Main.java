package m7.hm.Template;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Tea tea = new Tea("Green Tea", scanner);
        Coffee coffeeInteractive = new Coffee("Espresso", null, scanner); // интерактивно спросит про добавки
        Coffee coffeeNoCondiments = new Coffee("Latte", Boolean.FALSE, scanner); // программно без добавок
        HotChocolate hotChocolate = new HotChocolate("Hot Chocolate", scanner);

        System.out.println("=== Preparing Tea ===");
        tea.prepareRecipe();

        System.out.println("\n=== Preparing Coffee (interactive) ===");
        coffeeInteractive.prepareRecipe();

        System.out.println("\n=== Preparing Coffee (no condiments, programmatic) ===");
        coffeeNoCondiments.prepareRecipe();

        System.out.println("\n=== Preparing Hot Chocolate (custom sequence) ===");
        hotChocolate.prepareRecipe();

        System.out.println("\n=== Preparing Tea (forced no condiments) ===");
        tea.prepareRecipe(false);

        scanner.close();
    }
}