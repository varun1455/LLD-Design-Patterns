package DiscountCouponApplication.Coupon;

import DiscountCouponApplication.Cart;
import DiscountCouponApplication.Discount.DiscountFactory;
import DiscountCouponApplication.Discount.DiscountStrategy;
import DiscountCouponApplication.Discount.DiscountType;

public class LoyaltyCoupon extends TemplateCoupon{

    private double flatdis;
    private DiscountStrategy strategy;

    public LoyaltyCoupon(double flatdis){
        this.flatdis = flatdis;
        this.strategy = DiscountFactory.getInstance().selectedDiscountType(DiscountType.FLAT_DISCOUNT, flatdis, 0.0);
    }
    @Override
    public boolean isCouponApplicable(Cart c) {
        return c.getIsLoyalMember();
    }

    @Override
    public double getDiscount(Cart c) {
        System.out.println("Loyalty Discount " + strategy.calculateDiscount(c.getInitialTotal()));
        return strategy.calculateDiscount(c.getInitialTotal());
    }

    @Override
    public String couponName() {
        return "Loyalty Coupon";
    }
}
