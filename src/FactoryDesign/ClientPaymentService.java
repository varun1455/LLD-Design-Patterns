package FactoryDesign;

import java.util.Scanner;

public class ClientPaymentService {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the Payment Type");

        String type = scanner.nextLine().toUpperCase();
//        PaymentInterface payment;
//
//        if(type.equals("UPI")){
//            payment = new UpiPayment();
//        }
//        else if(type.equals("DEBITCARD")){
//            payment = new DebitCardPayment();
//        }
//        else{
//            throw new IllegalArgumentException("Invalid Payment type");
//        }
//
//        payment.createPayment();
//        payment.processPayment();
////        scanner.close();

    PaymentInterface payment = PaymentFactory.getPaymentType(type);
    payment.createPayment();
    payment.processPayment();

    }
}
