package FactoryDesign;

public class UpiPayment implements PaymentInterface {
    @Override
    public void createPayment() {
        System.out.println("Create payment  for Upi");
    }

    @Override
    public void processPayment() {
        System.out.println("Processing payment for Upi");
    }
}
