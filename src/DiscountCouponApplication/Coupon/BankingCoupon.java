package DiscountCouponApplication.Coupon;

import DiscountCouponApplication.Cart;
import DiscountCouponApplication.Discount.DiscountFactory;
import DiscountCouponApplication.Discount.DiscountStrategy;
import DiscountCouponApplication.Discount.DiscountType;

import java.util.Objects;

public class BankingCoupon extends TemplateCoupon {

    private String bankName;
    private DiscountStrategy strategy;
    private double thresholdAmt;
    private double percent;
    private double cap;

    public BankingCoupon(String bank, double cap, double percent, double thresholdAmt){
        this.bankName = bank;
        this.cap = cap;
        this.percent = percent;
        this.thresholdAmt = thresholdAmt;
        this.strategy = DiscountFactory.getInstance().selectedDiscountType(DiscountType.PERCENT_WITH_CAP_DISCOUNT,cap, percent );
    }
    @Override
    public boolean isCouponApplicable(Cart c) {
        return c.getInitialTotal()>=thresholdAmt && Objects.equals(c.getBankName(), bankName);
    }


    @Override
    public double getDiscount(Cart c) {
        System.out.println("Banking coupon Discount " + strategy.calculateDiscount(c.getInitialTotal()));
       return strategy.calculateDiscount(c.getInitialTotal());
    }

    @Override
    public String couponName() {
        return "Banking Coupon";
    }
}
