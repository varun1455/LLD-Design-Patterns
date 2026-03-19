package StateDesignPattern.VendingMachineApplication;

public class Product {
    public static int nextId = 0;
    public String productName;
    public double productPrice;
    public String productId;


    public Product(String productName, double productPrice) {
        this.productId = "product" + (++nextId);
        this.productName = productName;
        this.productPrice = productPrice;
    }

    public String getProductName() {
        return productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public String getProductId(){
        return productId;
    }
}
