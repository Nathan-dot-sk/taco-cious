package models;

/**
 * Sides that come with a taco at no extra cost.
 */
public enum Side {
    LIME_WEDGES("Lime Wedges"),
    CREMA("Crema");

    private final String displayName;

    Side(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
