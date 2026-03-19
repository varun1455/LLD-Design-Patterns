package FactoryDesign;

public class PaymentFactory {
    public static PaymentInterface getPaymentType(String payType){
        if(payType==null) throw new IllegalArgumentException("PayType is null");
        switch (payType.toUpperCase()){
            case "UPI":
                return new UpiPayment();
            case "DEBITCARD":
                return new DebitCardPayment();
            default:
                throw new IllegalArgumentException("Invalid PayType");
        }
    }
}
