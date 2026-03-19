package InventoryManagementSystem;

import InventoryManagementSystem.Products.Product;

import java.util.Map;

public class Warehouse {
    private int id;
    private String name;
    private String location;
    private Map<String, Product>products;
    public void addProduct(Product p, int quantity){}
    public void removeProduct(String sku, int quantity){}
    public int getAvailableQuantity(String sku){return 0;}

}
