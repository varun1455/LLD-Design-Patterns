package DiscountCouponApplication.Coupon;

import DiscountCouponApplication.Cart;
import DiscountCouponApplication.Discount.DiscountFactory;
import DiscountCouponApplication.Discount.DiscountStrategy;
import DiscountCouponApplication.Discount.DiscountType;

public class BulkPurchaseCoupon extends TemplateCoupon{

    private double thresholdAmt;
    private DiscountStrategy strategy;
    private double percent;

    public BulkPurchaseCoupon(double thresholdAmt, double percent){
        this.thresholdAmt = thresholdAmt;
        this.percent = percent;
        this.strategy = DiscountFactory.getInstance().selectedDiscountType(DiscountType.DISCOUNT_WITH_PERCENT, 0.0, percent);
    }
    @Override
    public boolean isCouponApplicable(Cart c) {
        return c.getInitialTotal() > thresholdAmt;
    }

    @Override
    public double getDiscount(Cart c) {
        System.out.println("Bulk Purchase Discount " + strategy.calculateDiscount(c.getInitialTotal()));
        return strategy.calculateDiscount(c.getInitialTotal());
    }

    @Override
    public String couponName() {
        return "Bulk Purchase Coupon";
    }
}
