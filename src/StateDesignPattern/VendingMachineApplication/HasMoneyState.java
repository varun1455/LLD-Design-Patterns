package StateDesignPattern.VendingMachineApplication;

public class HasMoneyState implements VendingMachineState{
    @Override
    public VendingMachineState insertMoney(VendingMachine vendingMachine, double amt) {

        vendingMachine.addToInsertedMoney(amt);
        System.out.println("Additional Money has been added");
        return vendingMachine.getHasMoneyState();

    }

    @Override
    public VendingMachineState selectItem(VendingMachine vendingMachine, String productId) {
        Product product = vendingMachine.getProductByID(productId);
        vendingMachine.setSelectedProduct(product);
        System.out.println("Product has been selected with id " + productId);
        if(product.getProductPrice()>vendingMachine.getInsertedMoney()){
            double rem = product.getProductPrice()-vendingMachine.getInsertedMoney();
            System.out.println("Item Price is " + rem + " greater than inserted Balance select any other product or add more " + rem);
            return vendingMachine.getHasMoneyState();

        }
        else if(product.getProductPrice()<vendingMachine.getInsertedMoney()){
            System.out.println("Item Price is less than inserted Balance");
            double rem = vendingMachine.getInsertedMoney()-product.getProductPrice();
            System.out.println("Returning remaining money " + rem);
            return vendingMachine.getDispenseState();
        }
        else return vendingMachine.getDispenseState();

    }

    @Override
    public VendingMachineState dispenseItem(VendingMachine vendingMachine) {
        System.out.println("Can't dispense item without selection");
        return vendingMachine.getHasMoneyState();
    }

    @Override
    public VendingMachineState refill(VendingMachine vendingMachine, int itemCount) {
        System.out.println("Can't refill as transaction in progress");
        return vendingMachine.getHasMoneyState();
    }

    @Override
    public VendingMachineState cancelTransaction(VendingMachine vendingMachine) {
        System.out.println("Transaction Cancelled Inserted Money has been returned " + vendingMachine.getInsertedMoney());
        return vendingMachine.getIdleState();
    }
}
