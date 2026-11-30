package com.qamadeeasy.pages;

/** One product: name, price, description, quantity and Add to cart. */
public class ProductDetailsPage extends BasePage {

    private static final String DETAILS_NAME = "details_name";
    private static final String DETAILS_PRICE = "details_price";
    private static final String DETAILS_DESCRIPTION = "details_description";
    private static final String QTY_VALUE = "qty_value";
    private static final String QTY_PLUS = "qty_plus";
    private static final String QTY_MINUS = "qty_minus";
    private static final String DETAILS_ADD_TO_CART = "details_add_to_cart";
    private static final String ADDED_MESSAGE = "added_message";
    private static final String BACK_BUTTON = "back_button";

    public String name() {
        return text(DETAILS_NAME);
    }

    public String price() {
        return text(DETAILS_PRICE);
    }

    public String description() {
        return text(DETAILS_DESCRIPTION);
    }

    public String quantity() {
        return text(QTY_VALUE);
    }

    public ProductDetailsPage increaseQuantity(int times) {
        for (int i = 0; i < times; i++) {
            tap(QTY_PLUS);
        }
        return this;
    }

    public ProductDetailsPage decreaseQuantity() {
        tap(QTY_MINUS);
        return this;
    }

    public boolean isPlusEnabled() {
        return isEnabled(QTY_PLUS);
    }

    public boolean isMinusEnabled() {
        return isEnabled(QTY_MINUS);
    }

    public ProductDetailsPage addToCart() {
        tap(DETAILS_ADD_TO_CART);
        return this;
    }

    public String addedMessage() {
        return text(ADDED_MESSAGE);
    }

    public ProductsPage goBack() {
        tap(BACK_BUTTON);
        return new ProductsPage();
    }
}
