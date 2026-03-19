package DiscountCouponApplication.Coupon;

import DiscountCouponApplication.Cart;
import DiscountCouponApplication.CartItem;
import DiscountCouponApplication.Discount.DiscountFactory;
import DiscountCouponApplication.Discount.DiscountStrategy;
import DiscountCouponApplication.Discount.DiscountType;

import java.util.Objects;

public class SeasonalCoupon extends TemplateCoupon{

    private String category;
    private double percent;
    DiscountStrategy strategy;

    public SeasonalCoupon(String category, double percent){
        this.category = category;
        this.percent = percent;
        this.strategy = DiscountFactory.getInstance().selectedDiscountType(DiscountType.DISCOUNT_WITH_PERCENT, 0, percent);
    }
    @Override
    public boolean isCouponApplicable(Cart c) {
       for(CartItem item: c.getItems()) {
//           System.out.println("Item " + item.getProduct().getCategory()) ;
           if(item.getProduct().getCategory()==category){
               return true;
           }
       }
       return false;
    }

    @Override
    public double getDiscount(Cart c) {
        double subtotal = 0.0;
        for(CartItem item: c.getItems()){

            if(Objects.equals(item.getProduct().getCategory(), category)){
                subtotal += item.itemPriceTotal();
            }

        }
        System.out.println("SubTotal in SeasonalCoupon " + subtotal );
        System.out.println("Seasonal Discount " + strategy.calculateDiscount(subtotal) );
        return strategy.calculateDiscount(subtotal);
    }

    @Override
    public String couponName() {
        return "Seasonal Coupon";
    }
}
