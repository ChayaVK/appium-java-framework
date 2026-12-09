package com.qamadeeasy.ch13;

public class CartPage extends BasePage {

    public CartPage() {
        super("Cart");
    }

    public void applyCoupon(String code) {
        System.out.println("Applying coupon " + code);
    }

    @Override
    public String getHelpText() {
        return super.getHelpText() + " + coupons are case sensitive";
    }
}
