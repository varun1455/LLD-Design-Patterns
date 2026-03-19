package InventoryManagementSystem;

import InventoryManagementSystem.Products.Product;

public interface ReplenishmentStrategy {
    public void replenish(Product p);
}
