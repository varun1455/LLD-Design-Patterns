package StateDesignPattern.VendingMachineApplication;

public class DispenseState implements VendingMachineState{

    @Override
    public VendingMachineState insertMoney(VendingMachine vendingMachine, double amt) {
        System.out.println("Dispense is in progress can't insert money right now");
        return vendingMachine.getDispenseState();
    }

    @Override
    public VendingMachineState selectItem(VendingMachine vendingMachine, String productId) {
        System.out.println("Can't select item right now dispense is under progress");
        return vendingMachine.getDispenseState();
    }

    @Override
    public VendingMachineState dispenseItem(VendingMachine vendingMachine) {
        System.out.println("Dispensing the item " + vendingMachine.getSelectedProduct().getProductName());
        vendingMachine.setProductCountInMachine(-1);
        System.out.println("Decrement the product count in machine " + vendingMachine.getProductCountInMachine());
        if(vendingMachine.getProductCountInMachine()==0) return vendingMachine.getSoldOutState();
        else return vendingMachine.getIdleState();
    }

    @Override
    public VendingMachineState refill(VendingMachine vendingMachine, int itemCount) {
        System.out.println("Can't do refill when dispense is under progress");
        return vendingMachine.getDispenseState();
    }

    @Override
    public VendingMachineState cancelTransaction(VendingMachine vendingMachine) {
        System.out.println("No Transaction to Cancel");
        return vendingMachine.getDispenseState();
    }
}
