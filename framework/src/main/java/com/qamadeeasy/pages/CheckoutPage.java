package com.qamadeeasy.pages;

import com.qamadeeasy.utils.Gestures;

/** Checkout form: delivery details, payment method and Place order. */
public class CheckoutPage extends BasePage {

    private static final String NAME_INPUT = "name_input";
    private static final String PHONE_INPUT = "phone_input";
    private static final String ADDRESS_INPUT = "address_input";
    private static final String PINCODE_INPUT = "pincode_input";
    private static final String PAYMENT_PREFIX = "payment_";
    private static final String SELECTED_PAYMENT = "selected_payment";
    private static final String CHECKOUT_COD_FEE = "checkout_cod_fee";
    private static final String CHECKOUT_TO_PAY = "checkout_to_pay";
    private static final String PLACE_ORDER_BUTTON = "place_order_button";
    private static final String ERROR_SUFFIX = "_error";

    public CheckoutPage enterName(String name) {
        type(NAME_INPUT, name);
        return this;
    }

    public CheckoutPage enterPhone(String phone) {
        type(PHONE_INPUT, phone);
        return this;
    }

    public CheckoutPage enterAddress(String address) {
        type(ADDRESS_INPUT, address);
        return this;
    }

    public CheckoutPage enterPincode(String pincode) {
        type(PINCODE_INPUT, pincode);
        return this;
    }

    // #region fill
    /** Fills all four fields; empty values are skipped, so validation can be tested. */
    public CheckoutPage fillDetails(
        String name,
        String phone,
        String address,
        String pincode
    ) {
        if (!name.isEmpty()) enterName(name);
        if (!phone.isEmpty()) enterPhone(phone);
        if (!address.isEmpty()) enterAddress(address);
        if (!pincode.isEmpty()) enterPincode(pincode);
        return this;
    }

    /** payment is "card", "upi" or "cod". */
    public CheckoutPage selectPayment(String payment) {
        scrollTo(PAYMENT_PREFIX + payment, 4);
        tap(PAYMENT_PREFIX + payment);
        return this;
    }

    public String selectedPayment() {
        return text(SELECTED_PAYMENT);
    }
    // #endregion

    public String codFee() {
        scrollTo(CHECKOUT_COD_FEE, 4);
        return text(CHECKOUT_COD_FEE);
    }

    public String amountToPay() {
        scrollTo(CHECKOUT_TO_PAY, 4);
        return text(CHECKOUT_TO_PAY);
    }

    // #region place
    /** Taps Place order. Use orderPlaced() or errorFor() afterwards to check the result. */
    public CheckoutPage tapPlaceOrder() {
        hideKeyboard();
        scrollTo(PLACE_ORDER_BUTTON, 5);
        tap(PLACE_ORDER_BUTTON);
        return this;
    }

    public OrderSuccessPage placeOrder() {
        tapPlaceOrder();
        return new OrderSuccessPage();
    }

    /** Error under a field: field is "name", "phone", "address", "pincode" or "payment". */
    public String errorFor(String field) {
        String errorId = field + ERROR_SUFFIX;
        for (int i = 0; i < 4 && !isVisible(errorId, 1); i++) {
            // The error may be above the visible area after scrolling down to Place order
            Gestures.scrollUp(driver);
        }
        return text(errorId);
    }
    // #endregion
}
