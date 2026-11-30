package com.qamadeeasy.pages;

/** One product: name, price, description, quantity and Add to cart. */
public class ProductDetailsPage extends BasePage {

    public String name() {
        return text("details_name");
    }

    public String price() {
        return text("details_price");
    }

    public String description() {
        return text("details_description");
    }

    public String quantity() {
        return text("qty_value");
    }

    public ProductDetailsPage increaseQuantity(int times) {
        for (int i = 0; i < times; i++) {
            tap("qty_plus");
        }
        return this;
    }

    public ProductDetailsPage decreaseQuantity() {
        tap("qty_minus");
        return this;
    }

    public boolean isPlusEnabled() {
        return isEnabled("qty_plus");
    }

    public boolean isMinusEnabled() {
        return isEnabled("qty_minus");
    }

    public ProductDetailsPage addToCart() {
        tap("details_add_to_cart");
        return this;
    }

    public String addedMessage() {
        return text("added_message");
    }

    public ProductsPage goBack() {
        tap("back_button");
        return new ProductsPage();
    }
}
