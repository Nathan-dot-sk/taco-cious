package models;

import java.util.ArrayList;
import java.util.List;

/**
 * An order holds every product the customer added.
 * The items stay in the order they were added, so the newest item is last.
 */
public class Order {
    private final List<Product> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product is required.");
        }
        items.add(product);
    }

    public List<Product> getItems() {
        return new ArrayList<>(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int getItemCount() {
        return items.size();
    }

    // Add up the price of every item in the order.
    public double getTotal() {
        double total = 0.0;
        for (Product item : items) {
            total = total + item.getPrice();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    // This method checks whether the order has at least one taco.
    public boolean hasTacos() {
        for (Product item : items) {
            if (item instanceof Taco) {
                return true;
            }
        }
        return false;
    }

    /**
     * An order can be checked out when it has at least one item.
     * If the order has no tacos, it must have chips & salsa or a drink.
     */
    public boolean canCheckout() {
        if (items.isEmpty()) {
            return false;
        }

        if (hasTacos()) {
            return true;
        }

        for (Product item : items) {
            if (item instanceof ChipsAndSalsa || item instanceof Drink) {
                return true;
            }
        }

        return false;
    }

    // This message explains why checkout is blocked.
    public String getCheckoutBlockReason() {
        if (items.isEmpty()) {
            return "Your order is empty. Add a taco, a drink, or chips & salsa first.";
        }

        if (!canCheckout()) {
            return "Orders without a taco must include chips & salsa or a drink.";
        }

        return "";
    }
}
