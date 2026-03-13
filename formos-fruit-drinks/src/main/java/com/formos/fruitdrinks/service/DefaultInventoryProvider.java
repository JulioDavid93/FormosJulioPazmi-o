package com.formos.fruitdrinks.service;

import com.formos.fruitdrinks.domain.IngredientStock;
import com.formos.fruitdrinks.domain.IngredientType;

import java.util.EnumMap;
import java.util.Map;

/**
 * Provides the hard-coded initial inventory for the vendor.
 * Quantities are sufficient to make several drinks of each type.
 */
public final class DefaultInventoryProvider {

    private DefaultInventoryProvider() {
    }

    public static IngredientStock createInitialInventory() {
        Map<IngredientType, Double> quantities = new EnumMap<>(IngredientType.class);
        // Fruits - enough for ~20 medium drinks each
        quantities.put(IngredientType.STRAWBERRIES, 6000.0);   // 6000g = 60 x 100g
        quantities.put(IngredientType.BANANAS, 7200.0);        // 7200g = 60 x 120g
        quantities.put(IngredientType.MANGOS, 8400.0);         // 8400g = 60 x 140g
        // Common ingredients for 60 x 300ml drinks
        quantities.put(IngredientType.ICE, 5400.0);            // 30ml * 3 * 60 = 5400ml
        quantities.put(IngredientType.CONDENSED_MILK, 3600.0); // 20ml * 3 * 60 = 3600ml
        quantities.put(IngredientType.SUGAR, 1440.0);          // 8g * 3 * 60 = 1440g
        return new IngredientStock(quantities);
    }
}
