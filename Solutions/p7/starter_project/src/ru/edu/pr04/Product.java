package ru.edu.pr04;
public class Product {
    private final String id; private final String name; private final double price;
    public Product(String id, String name, double price) {
        if (price < 0){throw new IllegalArgumentException("Product data");}
        if (id.isBlank()){throw new IllegalArgumentException("Product data");}
        if (name.isBlank()){throw new IllegalArgumentException("Product data");}
        this.id=id; this.name=name; this.price=price;
    }
    public String getId() { return id; } public String getName() { return name; } public double getPrice() { return price; }
}
