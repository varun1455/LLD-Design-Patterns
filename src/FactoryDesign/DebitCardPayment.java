package FactoryDesign;

public class DebitCardPayment implements PaymentInterface{
    @Override
    public void createPayment() {
        System.out.println("Create payment for debit card");
    }

    @Override
    public void processPayment() {
        System.out.println("Process payment for debit card");
    }
}
