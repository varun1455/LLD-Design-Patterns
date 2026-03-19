package StateDesignPattern.VendingMachineApplication;

import java.util.HashMap;
import java.util.Map;

public class VendingMachine {

    private VendingMachineState currentState;

    private VendingMachineState idleState;
    private VendingMachineState hasMoneyState;
    private VendingMachineState dispenseState;
    private VendingMachineState soldOutState;


    private Map<String, Product> inventory;
    private double insertedMoney;
    private Product selectedProduct;
    private int productCountInMachine;



    public VendingMachine(){
        idleState = new IdleState();
        hasMoneyState = new HasMoneyState();
        dispenseState = new DispenseState();
        soldOutState = new SoldOutState();

        currentState = idleState;

        inventory = new HashMap<>();
        insertedMoney = 0.0;
        selectedProduct = null;
        productCountInMachine = 1;

    }

    public void setProductCountInMachine(int itemCount){
        productCountInMachine += itemCount;
    }
    public int getProductCountInMachine(){
        return productCountInMachine;
    }

    public void setInsertedMoney(double money){
        insertedMoney = money;
    }
    public void addToInsertedMoney(double money){
        insertedMoney += money;
    }
    public void setSelectedProduct(Product product){
        this.selectedProduct = product;
    }
    public Product getSelectedProduct(){
        return selectedProduct;
    }

    public Product getProductByID(String productId){
        return inventory.get(productId);
    }

    public void addProduct(Product product){
        inventory.put(product.getProductId(), product);
    }

    public double getInsertedMoney() {
        return insertedMoney;
    }

    public VendingMachineState getCurrentState() {
        return currentState;
    }

    public double getProductPriceById(String productid){
            Product product = getProductByID(productid);
            return product.getProductPrice();
    }

    public VendingMachineState getIdleState() {
        return idleState;
    }

    public VendingMachineState getHasMoneyState() {
        return hasMoneyState;
    }

    public VendingMachineState getDispenseState() {
        return dispenseState;
    }

    public VendingMachineState getSoldOutState() {
        return soldOutState;
    }

    public void insertMoney(double amt){
            currentState = currentState.insertMoney(this,amt);
    }

    public void dispenseItem(){
            currentState = currentState.dispenseItem(this);
    }
    public void selectItem(String productId){
        currentState = currentState.selectItem(this, productId);

    }
    public void cancelTransaction(){

        currentState = currentState.cancelTransaction(this);
    }


    public void refill(int itemCount){
        currentState = currentState.refill(this, itemCount);
    }
}
