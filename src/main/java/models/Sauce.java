package models;

/**
 * The sauces a customer can add to a taco. Sauces are included.
 */
public enum Sauce {
    SALSA_VERDE("Salsa Verde"),
    SALSA_ROJA("Salsa Roja"),
    CHIPOTLE("Chipotle"),
    HABANERO("Habanero"),
    EXTRA_HOT("Extra Hot");

    private final String displayName;

    Sauce(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
