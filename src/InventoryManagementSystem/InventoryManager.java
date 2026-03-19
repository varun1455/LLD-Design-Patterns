package InventoryManagementSystem;

import InventoryManagementSystem.Products.ProductFactory;

import java.util.ArrayList;
import java.util.List;

public class InventoryManager {
    private static InventoryManager instance;
    private List<Warehouse> warehouseList;
    private ProductFactory productFactory;
    private ReplenishmentStrategy replenishmentStrategy;

    private InventoryManager(){
        warehouseList = new ArrayList<>();
    }

    public static synchronized InventoryManager getInstance(){
        if(instance==null) return instance = new InventoryManager();
        else return instance;
    }

}
