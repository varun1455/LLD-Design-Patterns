package DiscountCouponApplication.Discount;

public class DiscountWithFlatAmount implements DiscountStrategy{
    private double discountamount;

    public DiscountWithFlatAmount(double amount){
        this.discountamount = amount;
    }
    @Override
    public double calculateDiscount(double cartAmount){
        if(discountamount<cartAmount) return discountamount;
        else return 0;
    }
}
