package com.qamadeeasy.pages;

/** Shown after an order is placed. */
public class OrderSuccessPage extends BasePage {

    private static final String ORDER_SUCCESS_MESSAGE = "order_success_message";
    private static final String ORDER_ID = "order_id";
    private static final String ORDER_TOTAL = "order_total";
    private static final String ORDER_CUSTOMER = "order_customer";
    private static final String CONTINUE_SHOPPING_BUTTON = "continue_shopping_button";

    public boolean isOpen() {
        return isVisible(ORDER_SUCCESS_MESSAGE, 15);
    }

    public String message() {
        return text(ORDER_SUCCESS_MESSAGE);
    }

    /** For example "Order ID: QME1001". */
    public String orderIdText() {
        return text(ORDER_ID);
    }

    /** For example "Amount: ₹248". */
    public String amountText() {
        return text(ORDER_TOTAL);
    }

    public String customerText() {
        return text(ORDER_CUSTOMER);
    }

    public ProductsPage continueShopping() {
        tap(CONTINUE_SHOPPING_BUTTON);
        return new ProductsPage();
    }
}
