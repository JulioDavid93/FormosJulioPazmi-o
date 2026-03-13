package com.formos.fruitdrinks;

import com.formos.fruitdrinks.service.DefaultInventoryProvider;
import com.formos.fruitdrinks.service.InventoryService;
import com.formos.fruitdrinks.ui.ConsoleUI;

/**
 * Entry point for the Formos Blended Fruit Drinks Vendor application.
 */
public class Main {

    public static void main(String[] args) {
        var initialStock = DefaultInventoryProvider.createInitialInventory();
        var inventoryService = new InventoryService(initialStock);
        var consoleUI = new ConsoleUI(inventoryService);
        consoleUI.run();
    }
}
