package StateDesignPattern.VendingMachineApplication;

public class SoldOutState implements VendingMachineState{
    @Override
    public VendingMachineState insertMoney(VendingMachine vendingMachine, double amt) {
        System.out.println("Can't insert Money as Machine has been in sold out state");
        return vendingMachine.getSoldOutState();
    }

    @Override
    public VendingMachineState selectItem(VendingMachine vendingMachine, String productId) {
        System.out.println("Can't select Product as no machine has been in sold out state");
        return vendingMachine.getSoldOutState();
    }

    @Override
    public VendingMachineState dispenseItem(VendingMachine vendingMachine) {
        System.out.println("Can't Dispense Product as no machine has been in sold out state");
        return vendingMachine.getSoldOutState();
    }

    @Override
    public VendingMachineState refill(VendingMachine vendingMachine, int itemCount) {
        System.out.println("Refill in Progress as machine is empty");
        vendingMachine.setProductCountInMachine(5);
        System.out.println("Machine refilled again with " + itemCount + " products" );
        return vendingMachine.getIdleState();
    }

    @Override
    public VendingMachineState cancelTransaction(VendingMachine vendingMachine) {
        System.out.println("No Transaction to cancel");
        return vendingMachine.getSoldOutState();
    }
}
