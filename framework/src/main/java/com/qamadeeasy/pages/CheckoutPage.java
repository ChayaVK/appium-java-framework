package com.qamadeeasy.pages;

import com.qamadeeasy.utils.Gestures;

/** Checkout form: delivery details, payment method and Place order. */
public class CheckoutPage extends BasePage {

    public CheckoutPage enterName(String name) {
        type("name_input", name);
        return this;
    }

    public CheckoutPage enterPhone(String phone) {
        type("phone_input", phone);
        return this;
    }

    public CheckoutPage enterAddress(String address) {
        type("address_input", address);
        return this;
    }

    public CheckoutPage enterPincode(String pincode) {
        type("pincode_input", pincode);
        return this;
    }

    /** Fills all four fields; empty values are skipped, so validation can be tested. */
    public CheckoutPage fillDetails(String name, String phone, String address, String pincode) {
        if (!name.isEmpty()) enterName(name);
        if (!phone.isEmpty()) enterPhone(phone);
        if (!address.isEmpty()) enterAddress(address);
        if (!pincode.isEmpty()) enterPincode(pincode);
        return this;
    }

    /** payment is "card", "upi" or "cod". */
    public CheckoutPage selectPayment(String payment) {
        scrollTo("payment_" + payment, 4);
        tap("payment_" + payment);
        return this;
    }

    public String selectedPayment() {
        return text("selected_payment");
    }

    public String codFee() {
        scrollTo("checkout_cod_fee", 4);
        return text("checkout_cod_fee");
    }

    public String amountToPay() {
        scrollTo("checkout_to_pay", 4);
        return text("checkout_to_pay");
    }

    /** Taps Place order. Use orderPlaced() or errorFor() afterwards to check the result. */
    public CheckoutPage tapPlaceOrder() {
        hideKeyboard();
        scrollTo("place_order_button", 5);
        tap("place_order_button");
        return this;
    }

    public OrderSuccessPage placeOrder() {
        tapPlaceOrder();
        return new OrderSuccessPage();
    }

    /** Error under a field: field is "name", "phone", "address", "pincode" or "payment". */
    public String errorFor(String field) {
        String errorId = field + "_error";
        for (int i = 0; i < 4 && !isVisible(errorId, 1); i++) {
            // The error may be above the visible area after scrolling down to Place order
            Gestures.scrollUp(driver);
        }
        return text(errorId);
    }
}
