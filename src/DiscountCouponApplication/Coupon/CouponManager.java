package DiscountCouponApplication.Coupon;

import DiscountCouponApplication.Cart;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CouponManager {
    private static CouponManager couponManager;
    private TemplateCoupon coupon;
    private final Lock lock = new ReentrantLock();

    private CouponManager(){
        this.coupon = null;
    };

    public static CouponManager getInstance(){
        if(couponManager==null) return new CouponManager();
        else return couponManager;
    }

    public void registerCoupon(TemplateCoupon c){
        lock.lock();
        try{
            if(coupon==null){
                coupon = c;
            }else{
                TemplateCoupon temp = coupon;
                while(temp.getNextCoupon()!=null){
                    temp = temp.getNextCoupon();
                }
                temp.setNextCoupon(c);
            }
        }finally {
            lock.unlock();
        }

    }

    public List<String> getApplicableCoupons(Cart c){
        lock.lock();
        try{
            List<String> applicableCoupons = new ArrayList<>();
            TemplateCoupon curr = coupon;
            while(curr!=null){
                if(curr.isCouponApplicable(c)){
                    applicableCoupons.add(curr.couponName());
                }
                curr = curr.getNextCoupon();
            }
            return applicableCoupons;
        }finally {
            lock.unlock();
        }
    }

    public double applyAllCoupons(Cart c){
        lock.lock();
        try{
            if(coupon!=null) coupon.applyDiscount(c);
            return c.getFinalTotal();
        }finally {
            lock.unlock();
        }
    }


}
