package DiscountCouponApplication.Discount;

public class DiscountWithPercentWithCap implements DiscountStrategy{

    private double percent;
    private double cap;

    public DiscountWithPercentWithCap(double percent, double cap){
        this.percent = percent;
        this.cap = cap;
    }


    @Override
    public double calculateDiscount(double cartAmount) {
        double dis = cartAmount * (percent/100);
        return Math.min(dis, cap);
    }
}
