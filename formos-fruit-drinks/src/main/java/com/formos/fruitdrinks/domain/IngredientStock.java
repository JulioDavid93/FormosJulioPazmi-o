package com.formos.fruitdrinks.domain;

import java.util.EnumMap;
import java.util.Map;

/**
 * Represents the current stock of each ingredient type.
 * Immutable value object - modifications return new instances.
 */
public final class IngredientStock {
    private final Map<IngredientType, Double> quantities;

    public IngredientStock(Map<IngredientType, Double> quantities) {
        this.quantities = new EnumMap<>(quantities);
    }

    public double getQuantity(IngredientType type) {
        return quantities.getOrDefault(type, 0.0);
    }

    public Map<IngredientType, Double> getAllQuantities() {
        return new EnumMap<>(quantities);
    }

    /**
     * Creates a new stock with reduced quantities based on the given requirements.
     * Does not modify this instance.
     */
    public IngredientStock deduct(Map<IngredientType, Double> requirements) {
        Map<IngredientType, Double> newQuantities = new EnumMap<>(quantities);
        for (Map.Entry<IngredientType, Double> entry : requirements.entrySet()) {
            IngredientType type = entry.getKey();
            double current = newQuantities.getOrDefault(type, 0.0);
            double toDeduct = entry.getValue();
            newQuantities.put(type, current - toDeduct);
        }
        return new IngredientStock(newQuantities);
    }

    /**
     * Checks if there are enough ingredients to fulfill the requirements.
     */
    public boolean hasEnough(Map<IngredientType, Double> requirements) {
        return requirements.entrySet().stream()
                .allMatch(entry -> getQuantity(entry.getKey()) >= entry.getValue());
    }
}
