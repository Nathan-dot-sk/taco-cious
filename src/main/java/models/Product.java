package models;

public abstract class Product {
    // Stores the price of the product.
    private double price;

    // Constructor sets the product price.
    public Product(double price) {
        this.price = price;
    }

    // Returns the product price.
    public double getPrice() {
        return price;
    }
}
