package com.formos.fruitdrinks.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Calculates ingredient requirements for drinks based on flavors, size, and recipe.
 */
public final class RecipeCalculator {

    private static final double BLENDED_FRUIT_PER_100ML = 50.0;
    private static final double ICE_PER_100ML = 30.0;
    private static final double CONDENSED_MILK_PER_100ML = 20.0;
    private static final double SUGAR_PER_100ML = 8.0;

    private RecipeCalculator() {
    }

    /**
     * Calculates the total ingredient requirements for a drink.
     *
     * @param flavors List of flavors (for single or mixed drinks)
     * @param size    Drink size
     * @return Map of ingredient type to required quantity
     */
    public static Map<IngredientType, Double> calculateRequirements(List<Flavor> flavors, DrinkSize size) {
        Map<IngredientType, Double> requirements = new EnumMap<>(IngredientType.class);
        double multiplier = size.getMultiplier();

        // Each flavor contributes equally to the blended fruit portion (50ml per 100ml drink)
        double blendedFruitMlPerFlavor = (BLENDED_FRUIT_PER_100ML / flavors.size()) * multiplier;
        for (Flavor flavor : flavors) {
            // fruitGrams = (gramsPer100ml / 100) * blendedFruitMl
            double fruitGrams = (flavor.getGramsPer100ml() / 100.0) * blendedFruitMlPerFlavor;
            double currentFruit = requirements.getOrDefault(flavor.getFruitType(), 0.0);
            requirements.put(flavor.getFruitType(), currentFruit + fruitGrams);
        }

        // Common ingredients
        requirements.put(IngredientType.ICE, ICE_PER_100ML * multiplier);
        requirements.put(IngredientType.CONDENSED_MILK, CONDENSED_MILK_PER_100ML * multiplier);
        requirements.put(IngredientType.SUGAR, SUGAR_PER_100ML * multiplier);

        return requirements;
    }

    /**
     * Calculates ingredients for a single flavor drink.
     */
    public static Map<IngredientType, Double> calculateRequirements(Flavor flavor, DrinkSize size) {
        return calculateRequirements(List.of(flavor), size);
    }
}
