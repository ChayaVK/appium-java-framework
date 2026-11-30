package com.qamadeeasy.pages;

/** The cart: items, quantities, totals and Checkout. */
public class CartPage extends BasePage {

    private static final String EMPTY_CART_MESSAGE = "empty_cart_message";
    private static final String CART_ITEM_NAME_PREFIX = "cart_item_name_";
    private static final String CART_QTY_PREFIX = "cart_qty_";
    private static final String CART_PLUS_PREFIX = "cart_plus_";
    private static final String CART_MINUS_PREFIX = "cart_minus_";
    private static final String CART_REMOVE_PREFIX = "cart_remove_";
    private static final String CART_SUBTOTAL = "cart_subtotal";
    private static final String CART_DELIVERY = "cart_delivery";
    private static final String CART_TOTAL = "cart_total";
    private static final String CHECKOUT_BUTTON = "checkout_button";
    private static final String BACK_BUTTON = "back_button";

    public boolean isEmpty() {
        return isVisible(EMPTY_CART_MESSAGE, 5);
    }

    public String itemName(int productId) {
        return text(CART_ITEM_NAME_PREFIX + productId);
    }

    public String quantity(int productId) {
        return text(CART_QTY_PREFIX + productId);
    }

    public CartPage increaseQuantity(int productId) {
        tap(CART_PLUS_PREFIX + productId);
        return this;
    }

    public CartPage decreaseQuantity(int productId) {
        tap(CART_MINUS_PREFIX + productId);
        return this;
    }

    public CartPage remove(int productId) {
        tap(CART_REMOVE_PREFIX + productId);
        return this;
    }

    public String subtotal() {
        return text(CART_SUBTOTAL);
    }

    public String delivery() {
        return text(CART_DELIVERY);
    }

    public String total() {
        return text(CART_TOTAL);
    }

    /** Waits for the total to change, because it updates right after a tap. */
    public CartPage waitForTotal(String expected) {
        waitForText(CART_TOTAL, expected);
        return this;
    }

    public boolean isCheckoutEnabled() {
        return isEnabled(CHECKOUT_BUTTON);
    }

    public CheckoutPage checkout() {
        tap(CHECKOUT_BUTTON);
        return new CheckoutPage();
    }

    public ProductsPage goBack() {
        tap(BACK_BUTTON);
        return new ProductsPage();
    }
}
