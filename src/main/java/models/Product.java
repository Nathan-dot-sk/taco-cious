package models;

import java.util.List;

/**
 * Product is the parent class for everything the customer can order.
 * Taco, Drink, and ChipsAndSalsa all extend this class.
 */
public abstract class Product {

    // Every product must have a name.
    public abstract String getName();

    // Every product must be able to calculate its own price.
    public abstract double getPrice();

    // Every product must be able to describe itself for the order screen.
    public abstract List<String> getDescriptionLines();

    // This helper prints the product name and price together.
    public String getPriceSummary() {
        return getName() + " - " + formatPrice(getPrice());
    }

    // Round a price to two decimal places.
    protected static double roundPrice(double amount) {
        return Math.round(amount * 100.0) / 100.0;
    }

    // Format a number like 3.5 as $3.50.
    protected static String formatPrice(double amount) {
        return String.format("$%.2f", amount);
    }
}
