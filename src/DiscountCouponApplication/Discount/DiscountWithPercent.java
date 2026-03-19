package DiscountCouponApplication.Discount;

public class DiscountWithPercent implements DiscountStrategy{
    private double discountPercent;


    public DiscountWithPercent(double percent){
        this.discountPercent = percent;
    }
    @Override
    public double calculateDiscount(double cartAmount){
        return cartAmount * (discountPercent/100);
    }

}

