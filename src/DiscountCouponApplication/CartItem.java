package DiscountCouponApplication;

public class CartItem {

    private Product p;
    private int quantity;

    public CartItem(Product p, int quantity){
        this.p = p;
        this.quantity = quantity;
    }
    public double itemPriceTotal(){
        return p.getPrice()*quantity;
    }
    public Product getProduct(){
        return p;
    }
}
