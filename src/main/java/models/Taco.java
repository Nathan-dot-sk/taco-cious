package models;

import java.util.ArrayList;
import java.util.List;

/**
 * A taco has a size, a shell, toppings, sauces, and sides.
 * It extends Product because a taco is something the customer can order.
 */
public class Taco extends Product {
    private final TacoSize size;
    private final ShellType shell;
    private final List<TacoTopping> toppings;
    private final List<Sauce> sauces;
    private final List<Side> sides;
    private boolean coveredInSalsaAndQueso;

    public Taco(TacoSize size, ShellType shell) {
        if (size == null) {
            throw new IllegalArgumentException("Taco size is required.");
        }
        if (shell == null) {
            throw new IllegalArgumentException("Taco shell is required.");
        }
        this.size = size;
        this.shell = shell;
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.sides = new ArrayList<>();
    }

    public TacoSize getSize() {
        return size;
    }

    public ShellType getShell() {
        return shell;
    }

    @Override
    public String getName() {
        return size.getDisplayName() + " (" + shell.getDisplayName() + ")";
    }

    // The total price is the base price plus all toppings.
    @Override
    public double getPrice() {
        double total = size.getBasePrice();
        for (TacoTopping topping : toppings) {
            total = total + topping.getPrice(size);
        }
        return roundPrice(total);
    }

    // Add one regular serving of a topping.
    public void addTopping(Topping topping) {
        addTopping(topping, 1);
    }

    // Add a topping with a specific number of servings.
    public void addTopping(Topping topping, int quantity) {
        if (topping == null) {
            throw new IllegalArgumentException("Topping is required.");
        }

        // If this topping is already on the taco, just add more servings.
        for (TacoTopping existing : toppings) {
            if (existing.getTopping() == topping) {
                existing.addQuantity(quantity);
                return;
            }
        }

        toppings.add(new TacoTopping(topping, quantity));
    }

    public void removeTopping(Topping topping) {
        for (int i = 0; i < toppings.size(); i++) {
            if (toppings.get(i).getTopping() == topping) {
                toppings.remove(i);
                return;
            }
        }
    }

    public void removeTopping(int index) {
        if (index < 0 || index >= toppings.size()) {
            throw new IndexOutOfBoundsException("Invalid topping selection.");
        }
        toppings.remove(index);
    }

    public List<TacoTopping> getToppings() {
        return new ArrayList<>(toppings);
    }

    public void addSauce(Sauce sauce) {
        if (sauce != null && !sauces.contains(sauce)) {
            sauces.add(sauce);
        }
    }

    public void removeSauce(Sauce sauce) {
        sauces.remove(sauce);
    }

    public List<Sauce> getSauces() {
        return new ArrayList<>(sauces);
    }

    public void addSide(Side side) {
        if (side != null && !sides.contains(side)) {
            sides.add(side);
        }
    }

    public void removeSide(Side side) {
        sides.remove(side);
    }

    public List<Side> getSides() {
        return new ArrayList<>(sides);
    }

    public boolean isCoveredInSalsaAndQueso() {
        return coveredInSalsaAndQueso;
    }

    public void setCoveredInSalsaAndQueso(boolean coveredInSalsaAndQueso) {
        this.coveredInSalsaAndQueso = coveredInSalsaAndQueso;
    }

    // Build the lines that describe this taco on the screen and receipt.
    @Override
    public List<String> getDescriptionLines() {
        List<String> lines = new ArrayList<>();
        lines.add("Shell: " + shell.getDisplayName());
        lines.add("Base price: " + formatPrice(size.getBasePrice()));

        if (toppings.isEmpty()) {
            lines.add("Toppings: none");
        } else {
            lines.add("Toppings:");
            for (TacoTopping selection : toppings) {
                double price = selection.getPrice(size);
                if (price > 0) {
                    lines.add("  - " + selection.getDisplayName()
                            + " (+" + formatPrice(price) + ")");
                } else {
                    lines.add("  - " + selection.getDisplayName() + " (included)");
                }
            }
        }

        if (!sauces.isEmpty()) {
            lines.add("Sauces: " + joinSauces());
        }

        if (!sides.isEmpty()) {
            lines.add("Sides: " + joinSides());
        }

        if (coveredInSalsaAndQueso) {
            lines.add("Covered in salsa & queso: Yes");
        } else {
            lines.add("Covered in salsa & queso: No");
        }

        return lines;
    }

    private String joinSauces() {
        String result = "";
        for (int i = 0; i < sauces.size(); i++) {
            if (i > 0) {
                result = result + ", ";
            }
            result = result + sauces.get(i).getDisplayName();
        }
        return result;
    }

    private String joinSides() {
        String result = "";
        for (int i = 0; i < sides.size(); i++) {
            if (i > 0) {
                result = result + ", ";
            }
            result = result + sides.get(i).getDisplayName();
        }
        return result;
    }
}
