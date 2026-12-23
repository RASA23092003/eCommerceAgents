package com.basics.springai.Entity;

public class Product {

    private String name;
    private double price;
    private boolean inStock;
    private int maxPerOrder;
    private String description;

    public Product(String name, double price, boolean inStock,
                   int maxPerOrder, String description) {
        this.name = name;
        this.price = price;
        this.inStock = inStock;
        this.maxPerOrder = maxPerOrder;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public boolean isInStock() {
        return inStock;
    }

    public int getMaxPerOrder() {
        return maxPerOrder;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", inStock=" + inStock +
                ", maxPerOrder=" + maxPerOrder +
                ", description='" + description + '\'' +
                '}';
    }
}
