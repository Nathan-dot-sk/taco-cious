package models;

/**
 * Premium meat toppings.
 * The price depends on the taco size, and extra servings cost less.
 */
public enum Meat implements Topping {
    CARNE_ASADA("Carne Asada", 1.00, 2.00, 3.00, 0.50, 1.00, 1.50),
    AL_PASTOR("Al Pastor", 1.00, 2.00, 3.00, 0.50, 1.00, 1.50),
    CARNITAS("Carnitas", 1.00, 2.00, 3.00, 0.50, 1.00, 1.50),
    POLLO("Pollo", 1.00, 2.00, 3.00, 0.50, 1.00, 1.50),
    CHORIZO("Chorizo", 1.00, 2.00, 3.00, 0.50, 1.00, 1.50),
    PESCADO("Pescado", 1.00, 2.00, 3.00, 0.50, 1.00, 1.50);

    private final String displayName;
    private final double singlePrice;
    private final double threeTacoPrice;
    private final double burritoPrice;
    private final double singleExtraPrice;
    private final double threeTacoExtraPrice;
    private final double burritoExtraPrice;

    Meat(String displayName,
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
