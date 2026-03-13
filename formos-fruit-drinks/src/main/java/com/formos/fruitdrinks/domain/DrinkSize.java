package com.formos.fruitdrinks.domain;

/**
 * Represents the available drink sizes.
 * Base recipe is for 100ml. Sizes are multipliers.
 */
public enum DrinkSize {
    SMALL(200, "Small (200ml)"),
    MEDIUM(300, "Medium (300ml)"),
    LARGE(400, "Large (400ml)");

    private final int volumeMl;
    private final String displayName;

    DrinkSize(int volumeMl, String displayName) {
        this.volumeMl = volumeMl;
        this.displayName = displayName;
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Returns the multiplier for the base 100ml recipe.
     */
    public double getMultiplier() {
        return volumeMl / 100.0;
    }
}
