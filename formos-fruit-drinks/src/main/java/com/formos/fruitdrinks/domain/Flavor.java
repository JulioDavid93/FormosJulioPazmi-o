package com.formos.fruitdrinks.domain;

import java.util.EnumMap;
import java.util.Map;

/**
 * Represents the fruit flavors available for blended drinks.
 * Each flavor defines how much fruit (in grams) is needed per 100ml of blended fruit.
 */
public enum Flavor {
    STRAWBERRY("Strawberry", IngredientType.STRAWBERRIES, 100),
    BANANA("Banana", IngredientType.BANANAS, 120),
    MANGO("Mango", IngredientType.MANGOS, 140);

    private final String displayName;
    private final IngredientType fruitType;
    private final double gramsPer100ml;

    Flavor(String displayName, IngredientType fruitType, double gramsPer100ml) {
        this.displayName = displayName;
        this.fruitType = fruitType;
        this.gramsPer100ml = gramsPer100ml;
    }

    public String getDisplayName() {
        return displayName;
    }

    public IngredientType getFruitType() {
        return fruitType;
    }

    public double getGramsPer100ml() {
        return gramsPer100ml;
    }

    /**
     * Returns the base recipe ingredients per 100ml.
     * 50ml blended fruit, 30ml ice, 20ml condensed milk, 8g sugar
     */
    public static Map<IngredientType, Double> getBaseRecipePer100ml() {
        Map<IngredientType, Double> recipe = new EnumMap<>(IngredientType.class);
        recipe.put(IngredientType.ICE, 30.0);
        recipe.put(IngredientType.CONDENSED_MILK, 20.0);
        recipe.put(IngredientType.SUGAR, 8.0);
        return recipe;
    }
}
