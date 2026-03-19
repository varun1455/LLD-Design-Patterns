package DiscountCouponApplication;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<CartItem> items = new ArrayList<>();
    private boolean isLoyalMember;
    private double initialTotal = 0.0;
    private double finalTotal = 0.0;
    private String bankName;


    public void addProduct(Product p, int quantity){
        CartItem cartItem = new CartItem(p, quantity);
        items.add(cartItem);
        initialTotal += cartItem.itemPriceTotal();
    }

    public double getInitialTotal() {
        return initialTotal;
    }

    public double getFinalTotal(){
        return finalTotal;
    }

    public void setLoyalMember(boolean isLoyalMember){
               this.isLoyalMember = isLoyalMember;
    }
    public boolean getIsLoyalMember(){
        return isLoyalMember;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void setBankName(String bank){
        this.bankName = bank;
    }

    public String getBankName(){
        return bankName;
    }
    public void applyDiscount(double discount){

        initialTotal-= discount;
        System.out.println(initialTotal + " in applyDiscount Function");
        if(initialTotal<0){ initialTotal=0.0; finalTotal = 0.0;}
        else finalTotal = initialTotal;
    }
}
