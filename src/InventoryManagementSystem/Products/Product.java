package InventoryManagementSystem.Products;

public abstract class Product {
    private String sku;
    private String name;
    private int quantity;
    private double price;
    private int threshold;
    private ProductCategoryType category;

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setThreshold(int threshold) {
        this.threshold = threshold;
    }

    public void setCategory(ProductCategoryType category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public int getThreshold() {
        return threshold;
    }

    public ProductCategoryType getCategory() {
        return category;
    }
}
