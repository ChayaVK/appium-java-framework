package com.qamadeeasy.pages;

/** The cart: items, quantities, totals and Checkout. */
public class CartPage extends BasePage {

    public boolean isEmpty() {
        return isVisible("empty_cart_message", 5);
    }

    public String itemName(int productId) {
        return text("cart_item_name_" + productId);
    }

    public String quantity(int productId) {
        return text("cart_qty_" + productId);
    }

    public CartPage increaseQuantity(int productId) {
        tap("cart_plus_" + productId);
        return this;
    }

    public CartPage decreaseQuantity(int productId) {
        tap("cart_minus_" + productId);
        return this;
    }

    public CartPage remove(int productId) {
        tap("cart_remove_" + productId);
        return this;
    }

    public String subtotal() {
        return text("cart_subtotal");
    }

    public String delivery() {
        return text("cart_delivery");
    }

    public String total() {
        return text("cart_total");
    }

    /** Waits for the total to change, because it updates right after a tap. */
    public CartPage waitForTotal(String expected) {
        waitForText("cart_total", expected);
        return this;
    }

    public boolean isCheckoutEnabled() {
        return isEnabled("checkout_button");
    }

    public CheckoutPage checkout() {
        tap("checkout_button");
        return new CheckoutPage();
    }

    public ProductsPage goBack() {
        tap("back_button");
        return new ProductsPage();
    }
}
