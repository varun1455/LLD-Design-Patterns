package InventoryManagementSystem.Products;


public class ProductFactory {
    public static Product createProductByCategory(String type){
        ProductCategoryType productCategoryType = ProductCategoryType.valueOf(type.toUpperCase());
        return switch (productCategoryType){
            case CLOTHING -> new ClothingProduct();
            case GROCERY -> new GroceryProduct();
            case ELECTRONICS -> new ElectronicsProduct();
            case FURNITURE -> new FurnitureProduct();
            default -> throw new IllegalArgumentException("Invalid Product Type");
        };

    }
}
