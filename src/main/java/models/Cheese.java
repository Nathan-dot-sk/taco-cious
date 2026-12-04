package models;

/**
 * Premium cheese toppings.
 * The price depends on the taco size, and extra servings cost less.
 */
public enum Cheese implements Topping {
    QUESO_FRESCO("Queso Fresco", 0.75, 1.50, 2.25, 0.30, 0.60, 0.90),
    OAXACA("Oaxaca", 0.75, 1.50, 2.25, 0.30, 0.60, 0.90),
    COTIJA("Cotija", 0.75, 1.50, 2.25, 0.30, 0.60, 0.90),
    CHEDDAR("Cheddar", 0.75, 1.50, 2.25, 0.30, 0.60, 0.90);

    private final String displayName;
    private final double singlePrice;
    private final double threeTacoPrice;
    private final double burritoPrice;
    private final double singleExtraPrice;
    private final double threeTacoExtraPrice;
    private final double burritoExtraPrice;

    Cheese(String displayName,
           double singlePrice,
           double threeTacoPrice,
           double burritoPrice,
           double singleExtraPrice,
           double threeTacoExtraPrice,
           double burritoExtraPrice) {
        this.displayName = displayName;
        this.singlePrice = singlePrice;
        this.threeTacoPrice = threeTacoPrice;
        this.burritoPrice = burritoPrice;
        this.singleExtraPrice = singleExtraPrice;
        this.threeTacoExtraPrice = threeTacoExtraPrice;
        this.burritoExtraPrice = burritoExtraPrice;
    }

    @Override
    public String getDisplayName() {
        return displayName;
    }

    @Override
    public double getPrice(TacoSize size) {
        if (size == TacoSize.SINGLE) {
            return singlePrice;
        } else if (size == TacoSize.THREE_TACO) {
            return threeTacoPrice;
        } else {
            return burritoPrice;
        }
    }

    @Override
    public double getExtraPrice(TacoSize size) {
        if (size == TacoSize.SINGLE) {
            return singleExtraPrice;
        } else if (size == TacoSize.THREE_TACO) {
            return threeTacoExtraPrice;
        } else {
            return burritoExtraPrice;
        }
    }

    @Override
    public boolean isPremium() {
        return true;
    }
}
