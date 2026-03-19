package DiscountCouponApplication.Discount;

public class DiscountFactory {

        public static DiscountFactory instance;

        private DiscountFactory(){};

        public static DiscountFactory getInstance(){
            if(instance==null) return new DiscountFactory();
            else return instance;
        }

        public DiscountStrategy selectedDiscountType(DiscountType type, double amt, double percent){
            switch (type){
                case FLAT_DISCOUNT -> {
                    return new DiscountWithFlatAmount(amt);
                }
                case DISCOUNT_WITH_PERCENT -> {
                    return new DiscountWithPercent(percent);
                }
                case PERCENT_WITH_CAP_DISCOUNT -> {
                    return new DiscountWithPercentWithCap(percent, amt);
                }
                default -> throw new IllegalArgumentException("Invalid Discount Type");
            }
        }
}