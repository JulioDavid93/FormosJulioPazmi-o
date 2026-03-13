package com.formos.fruitdrinks.service;

import com.formos.fruitdrinks.domain.DrinkSize;
import com.formos.fruitdrinks.domain.Flavor;
import com.formos.fruitdrinks.domain.IngredientStock;
import com.formos.fruitdrinks.domain.IngredientType;
import com.formos.fruitdrinks.domain.RecipeCalculator;

import java.util.List;
import java.util.Map;

/**
 * Service responsible for managing inventory and sales operations.
 */
public class InventoryService {

    private static final int LOW_STOCK_THRESHOLD_DRINKS = 4;

    private IngredientStock stock;

    public InventoryService(IngredientStock initialStock) {
        this.stock = initialStock;
    }

    /**
     * Gets the current inventory.
     */
    public IngredientStock getCurrentInventory() {
        return stock;
    }

    /**
     * Attempts to sell a drink. Reduces inventory if successful.
     *
     * @param flavors List of flavors (single or mixed)
     * @param size    Drink size
     * @return SaleResult with success status and optional error message
     */
    public SaleResult sellDrink(List<Flavor> flavors, DrinkSize size) {
        Map<IngredientType, Double> requirements = RecipeCalculator.calculateRequirements(flavors, size);

        if (!stock.hasEnough(requirements)) {
            return SaleResult.denied("Not enough ingredients to make this drink. Please check inventory.");
        }

        stock = stock.deduct(requirements);
        return SaleResult.success();
    }

    /**
     * Attempts to sell a single-flavor drink.
     */
    public SaleResult sellDrink(Flavor flavor, DrinkSize size) {
        return sellDrink(List.of(flavor), size);
    }

    /**
     * Checks if any ingredient is below the threshold for 4 more drinks of the given type.
     */
    public boolean hasLowStockWarning(List<Flavor> flavors, DrinkSize size) {
        Map<IngredientType, Double> requirementsPerDrink = RecipeCalculator.calculateRequirements(flavors, size);
        for (Map.Entry<IngredientType, Double> entry : requirementsPerDrink.entrySet()) {
            double requiredForFour = entry.getValue() * LOW_STOCK_THRESHOLD_DRINKS;
            if (stock.getQuantity(entry.getKey()) < requiredForFour) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the ingredients that are running low (below threshold for 4 drinks).
     */
    public List<IngredientType> getLowStockIngredients(List<Flavor> flavors, DrinkSize size) {
        Map<IngredientType, Double> requirementsPerDrink = RecipeCalculator.calculateRequirements(flavors, size);
        return requirementsPerDrink.entrySet().stream()
                .filter(entry -> stock.getQuantity(entry.getKey()) < entry.getValue() * LOW_STOCK_THRESHOLD_DRINKS)
                .map(Map.Entry::getKey)
                .toList();
    }

    /**
     * Result of a sale attempt.
     */
    public record SaleResult(boolean success, String errorMessage) {
        public static SaleResult success() {
            return new SaleResult(true, null);
        }

        public static SaleResult denied(String message) {
            return new SaleResult(false, message);
        }
    }
}
