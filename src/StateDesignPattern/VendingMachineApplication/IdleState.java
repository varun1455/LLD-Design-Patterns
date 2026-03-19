package StateDesignPattern.VendingMachineApplication;

public class IdleState implements VendingMachineState{
    @Override
    public VendingMachineState insertMoney(VendingMachine vendingMachine, double amt) {
        vendingMachine.setInsertedMoney(amt);
        System.out.println("Amount has been inserted");
        return vendingMachine.getHasMoneyState();

    }

    @Override
    public VendingMachineState selectItem(VendingMachine vendingMachine, String productId) {
        System.out.println("Can't select Item without money");
        return vendingMachine.getIdleState();
    }

    @Override
    public VendingMachineState dispenseItem(VendingMachine vendingMachine) {
        System.out.println("Can't dispense Item without money");
        return vendingMachine.getIdleState();
    }

    @Override
    public VendingMachineState refill(VendingMachine vendingMachine, int itemCount) {
            vendingMachine.setProductCountInMachine(itemCount);
        System.out.println("Product has been refilled");
            return vendingMachine.getIdleState();
    }

    @Override
    public VendingMachineState cancelTransaction(VendingMachine vendingMachine) {
        System.out.println("No Transaction to cancel");
        return vendingMachine.getIdleState();
    }
}
