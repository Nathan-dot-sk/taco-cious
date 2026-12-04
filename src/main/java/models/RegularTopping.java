package models;

/**
 * Regular toppings are included in the price of the taco, even extras.
 */
public enum RegularTopping implements Topping {
    LETTUCE("Lettuce"),
    CILANTRO("Cilantro"),
    ONIONS("Onions"),
    TOMATOES("Tomatoes"),
    JALAPENOS("Jalape\u00f1os"),
    RADISHES("Radishes"),
    PICO_DE_GALLO("Pico de Gallo"),
    GUACAMOLE("Guacamole"),
    CORN("Corn");

    private final String displayName;

    RegularTopping(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String getDisplayName() {
        return displayName;
    }

    @Override
    public double getPrice(TacoSize size) {
        return 0.0;
    }

    @Override
    public double getExtraPrice(TacoSize size) {
        return 0.0;
    }

    @Override
    public boolean isPremium() {
        return false;
    }
}
