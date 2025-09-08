package com.invoice.models;

public class Product {
    private String productId;
    private String name;
    private String description;
    private double price;
    private int stock;
    
    public Product(String name, String description, double price) {
        this.productId = generateProductId();
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = 0;
    }
    
    private String generateProductId() {
        return "PROD" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getProductId() {
        return productId;
    }
    
    public void setProductId(String productId) {
        this.productId = productId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public int getStock() {
        return stock;
    }
    
    public void setStock(int stock) {
        this.stock = stock;
    }
    
    public void updateStock(int quantity) {
        this.stock += quantity;
    }
    
    @Override
    public String toString() {
        return "Product{" +
                "productId='" + productId + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                '}';
    }
}
