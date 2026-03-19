package DiscountCouponApplication;

import DiscountCouponApplication.Coupon.*;

import java.util.List;

public class ClientApp {
    public static void main(String[] args) {
        CouponManager cm = CouponManager.getInstance();
        cm.registerCoupon(new SeasonalCoupon("Electronics", 10));
        cm.registerCoupon(new BulkPurchaseCoupon(5000, 15));
        cm.registerCoupon(new BankingCoupon("HDFC", 799, 12.5, 9999.99 ));
        cm.registerCoupon(new LoyaltyCoupon(1000));


        Product p1 = new Product("Zara Men's T-shirt", "Fashion", 1999.49 );
        Product p2 = new Product("Puma Sneakers", "Footwear", 3999.75);
        Product p3 = new Product("One Plus Nord CE 13 Pro", "Electronics", 27499.30);
        Product p4 = new Product("Fastrack Digital Watch", "Electronics", 6999.22);

        Cart cart = new Cart();
        cart.addProduct(p1, 1);
        cart.addProduct(p3, 1);
        cart.addProduct(p4, 1);
        cart.setBankName("HDFC");
        cart.setLoyalMember(true);

        System.out.println("Initial Total " + cart.getInitialTotal());

        List<String>applicableCoupons = cm.getApplicableCoupons(cart);
        System.out.println("Applicable Coupons");
        for(String name: applicableCoupons){
            System.out.println(name);
        }

        double finalTotal = cm.applyAllCoupons(cart);
        System.out.println("Final Total After Coupons Applied " + finalTotal);




    }
}
