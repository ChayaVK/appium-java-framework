package com.qamadeeasy.pages;

/** Shown after an order is placed. */
public class OrderSuccessPage extends BasePage {

    public boolean isOpen() {
        return isVisible("order_success_message", 15);
    }

    public String message() {
        return text("order_success_message");
    }

    /** For example "Order ID: QME1001". */
    public String orderIdText() {
        return text("order_id");
    }

    /** For example "Amount: ₹248". */
    public String amountText() {
        return text("order_total");
    }

    public String customerText() {
        return text("order_customer");
    }

    public ProductsPage continueShopping() {
        tap("continue_shopping_button");
        return new ProductsPage();
    }
}
