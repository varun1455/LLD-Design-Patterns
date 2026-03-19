package StateDesignPattern.VendingMachineApplication;

public class ClientDemo{

    public static void main(String[] args) {
        VendingMachine vm = new VendingMachine();

        vm.addProduct(new Product("Parle G Biscuit", 20.00));
        vm.addProduct(new Product("Haldiram Sev", 10.00));
        vm.addProduct(new Product("Fanta", 25.00));
        vm.addProduct(new Product("Dairy Milk Chocolate", 40.00));
        vm.addProduct(new Product("Oreo Biscuit", 30.00));


        System.out.println("Finding the price of Fanta");
        System.out.println(vm.getProductPriceById("product3"));

        System.out.println(vm.getCurrentState());

        vm.insertMoney(18.00);
        System.out.println(vm.getInsertedMoney());
        System.out.println(vm.getCurrentState());
        vm.cancelTransaction();
        vm.selectItem("product2");
        System.out.println(vm.getCurrentState());
        System.out.println(vm.getCurrentState());
        vm.insertMoney(15.00);
        System.out.println(vm.getInsertedMoney());
        System.out.println(vm.getCurrentState());
        vm.selectItem("product2");
        System.out.println(vm.getCurrentState());
        vm.insertMoney(5.00);
        System.out.println(vm.getInsertedMoney());
        vm.cancelTransaction();
        vm.dispenseItem();
        System.out.println(vm.getCurrentState());
        vm.refill(10);


    }
}
