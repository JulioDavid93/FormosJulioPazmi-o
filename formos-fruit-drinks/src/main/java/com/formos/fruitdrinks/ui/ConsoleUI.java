package com.formos.fruitdrinks.ui;

import com.formos.fruitdrinks.domain.DrinkSize;
import com.formos.fruitdrinks.domain.Flavor;
import com.formos.fruitdrinks.domain.IngredientStock;
import com.formos.fruitdrinks.domain.IngredientType;
import com.formos.fruitdrinks.service.InventoryService;
import com.formos.fruitdrinks.service.InventoryService.SaleResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Console user interface for the fruit drinks vendor application.
 */
public class ConsoleUI {

    private final InventoryService inventoryService;
    private final Scanner scanner;

    public ConsoleUI(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        printWelcome();
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            if (choice.isEmpty()) {
                continue;
            }
            switch (choice.toLowerCase()) {
                case "1" -> listInventory();
                case "2" -> sellSingleDrink();
                case "3" -> sellMixedDrink();
                case "4" -> {
                    printGoodbye();
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.\n");
            }
        }
    }

    private void printWelcome() {
        System.out.println("========================================");
        System.out.println("  Formos Blended Fruit Drinks Vendor");
        System.out.println("========================================");
        System.out.println();
    }

    private void printMenu() {
        System.out.println("--- Menu ---");
        System.out.println("1. List current inventory");
        System.out.println("2. Sell a single-flavor drink");
        System.out.println("3. Sell a mixed-fruit drink");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    private void listInventory() {
        System.out.println("\n--- Current Inventory ---");
        IngredientStock stock = inventoryService.getCurrentInventory();
        for (IngredientType type : IngredientType.values()) {
            double qty = stock.getQuantity(type);
            System.out.printf("  %s: %.1f %s%n", type.getDisplayName(), qty, type.getUnit());
        }
        System.out.println();
    }

    private void sellSingleDrink() {
        Flavor flavor = selectFlavor();
        if (flavor == null) return;

        DrinkSize size = selectSize();
        if (size == null) return;

        processSale(List.of(flavor), size);
    }

    private void sellMixedDrink() {
        System.out.println("\nSelect flavors for mixed drink (comma-separated, e.g. 1,2):");
        for (Flavor f : Flavor.values()) {
            System.out.printf("  %d. %s%n", f.ordinal() + 1, f.getDisplayName());
        }
        System.out.print("Your choice: ");
        String input = scanner.nextLine().trim();

        List<Flavor> flavors = parseFlavorSelection(input);
        if (flavors == null || flavors.isEmpty()) {
            System.out.println("Invalid selection. Sale cancelled.\n");
            return;
        }
        if (flavors.size() == 1) {
            System.out.println("Tip: For single flavor, use option 2. Processing as single flavor.\n");
        }

        DrinkSize size = selectSize();
        if (size == null) return;

        processSale(flavors, size);
    }

    private Flavor selectFlavor() {
        System.out.println("\nSelect flavor:");
        for (Flavor f : Flavor.values()) {
            System.out.printf("  %d. %s%n", f.ordinal() + 1, f.getDisplayName());
        }
        System.out.print("Your choice: ");
        String input = scanner.nextLine().trim();
        try {
            int idx = Integer.parseInt(input);
            if (idx >= 1 && idx <= Flavor.values().length) {
                return Flavor.values()[idx - 1];
            }
        } catch (NumberFormatException ignored) {
        }
        System.out.println("Invalid selection.\n");
        return null;
    }

    private List<Flavor> parseFlavorSelection(String input) {
        String[] parts = input.split(",");
        List<Flavor> result = new ArrayList<>();
        for (String part : parts) {
            try {
                int idx = Integer.parseInt(part.trim());
                if (idx >= 1 && idx <= Flavor.values().length) {
                    Flavor f = Flavor.values()[idx - 1];
                    if (!result.contains(f)) {
                        result.add(f);
                    }
                }
            } catch (NumberFormatException ignored) {
            }
        }
        return result;
    }

    private DrinkSize selectSize() {
        System.out.println("\nSelect size:");
        for (DrinkSize s : DrinkSize.values()) {
            System.out.printf("  %d. %s%n", s.ordinal() + 1, s.getDisplayName());
        }
        System.out.print("Your choice: ");
        String input = scanner.nextLine().trim();
        try {
            int idx = Integer.parseInt(input);
            if (idx >= 1 && idx <= DrinkSize.values().length) {
                return DrinkSize.values()[idx - 1];
            }
        } catch (NumberFormatException ignored) {
        }
        System.out.println("Invalid selection.\n");
        return null;
    }

    private void processSale(List<Flavor> flavors, DrinkSize size) {
        // Check for low stock warning
        if (inventoryService.hasLowStockWarning(flavors, size)) {
            var lowItems = inventoryService.getLowStockIngredients(flavors, size);
            System.out.println("\n*** WARNING: Low stock! The following ingredients are below the level");
            System.out.println("    required to make 4 more drinks of this type:");
            for (IngredientType type : lowItems) {
                System.out.println("    - " + type.getDisplayName());
            }
            System.out.print("Proceed with sale anyway? (y/n): ");
            if (!scanner.nextLine().trim().equalsIgnoreCase("y")) {
                System.out.println("Sale cancelled.\n");
                return;
            }
        }

        SaleResult result = inventoryService.sellDrink(flavors, size);
        if (result.success()) {
            String drinkDesc = flavors.size() == 1
                    ? flavors.get(0).getDisplayName()
                    : flavors.stream().map(Flavor::getDisplayName).reduce((a, b) -> a + " + " + b).orElse("");
            System.out.printf("%nSale successful! %s %s drink sold.%n%n", drinkDesc, size.getDisplayName());
        } else {
            System.out.println("\n*** SALE DENIED: " + result.errorMessage() + "\n");
        }
    }

    private void printGoodbye() {
        System.out.println("\nThank you for using Formos Fruit Drinks. Goodbye!");
    }
}
