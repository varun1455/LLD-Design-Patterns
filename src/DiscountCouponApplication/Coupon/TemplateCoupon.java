package DiscountCouponApplication.Coupon;

import DiscountCouponApplication.Cart;

public abstract class TemplateCoupon {
    private TemplateCoupon nextCoupon;

    public TemplateCoupon(){
        this.nextCoupon = null;
    }
    public void setNextCoupon(TemplateCoupon nextCoupon){
        this.nextCoupon = nextCoupon;
    }
    public TemplateCoupon getNextCoupon(){
        return nextCoupon;
    }

    public void applyDiscount(Cart c){
        if(isCouponApplicable(c)){
            double discount = getDiscount(c);
            c.applyDiscount(discount);
            if(!isCouponCombinable()) return;
        }
        if(nextCoupon!=null) nextCoupon.applyDiscount(c);
    };

    public abstract boolean isCouponApplicable(Cart c);
    public boolean isCouponCombinable(){return true;}
    public abstract double getDiscount(Cart c);
    public abstract String couponName();

}
