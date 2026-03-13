package com.formos.fruitdrinks.domain;

/**
 * Represents the types of ingredients used in blended fruit drinks.
 */
public enum IngredientType {
    STRAWBERRIES("Strawberries", "g"),
    BANANAS("Bananas", "g"),
    MANGOS("Mangos", "g"),
    ICE("Ice", "ml"),
    CONDENSED_MILK("Condensed Milk", "ml"),
    SUGAR("Sugar", "g");

    private final String displayName;
    private final String unit;

    IngredientType(String displayName, String unit) {
        this.displayName = displayName;
        this.unit = unit;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getUnit() {
        return unit;
    }
}
