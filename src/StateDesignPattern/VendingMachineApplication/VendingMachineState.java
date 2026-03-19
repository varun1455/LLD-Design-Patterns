package StateDesignPattern.VendingMachineApplication;

public interface VendingMachineState {
    public VendingMachineState insertMoney(VendingMachine vendingMachine, double amt);
    public VendingMachineState selectItem(VendingMachine vendingMachine, String productId);
    public VendingMachineState dispenseItem(VendingMachine vendingMachine);
    public VendingMachineState refill(VendingMachine vendingMachine, int productId);
    public VendingMachineState cancelTransaction(VendingMachine vendingMachine);
}
