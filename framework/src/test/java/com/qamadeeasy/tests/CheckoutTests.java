package com.qamadeeasy.tests;

import com.qamadeeasy.pages.CheckoutPage;
import com.qamadeeasy.pages.OrderSuccessPage;
import com.qamadeeasy.utils.JsonDataReader;
import java.util.Map;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {

    private CheckoutPage openCheckoutWithUsbCable() {
        return loginAsQaUser().addToCart(6).openCart().checkout();
    }

    @Test(
        groups = { "smoke", "regression" },
        description = "A complete order is placed successfully"
    )
    public void placeOrderSuccessfully() {
        OrderSuccessPage success = openCheckoutWithUsbCable()
            .fillDetails("Asha Rao", "9876543210", "12 MG Road, Bengaluru", "560001")
            .selectPayment("upi")
            .placeOrder();
        Assert.assertTrue(success.isOpen(), "Order success screen did not open");
        Assert.assertEquals(success.message(), "Thank you for your order!");
        Assert.assertTrue(
            success.orderIdText().matches("Order ID: QME\\d{4}"),
            "Unexpected order ID: " + success.orderIdText()
        );
        Assert.assertEquals(success.amountText(), "Amount: ₹248");
        Assert.assertEquals(success.customerText(), "Deliver to: Asha Rao");
    }

    @Test(groups = { "regression" }, description = "Cash on delivery adds a ₹30 fee")
    public void cashOnDeliveryAddsFee() {
        CheckoutPage checkout = openCheckoutWithUsbCable().selectPayment("cod");
        Assert.assertEquals(
            checkout.selectedPayment(),
            "Selected payment: Cash on delivery"
        );
        Assert.assertEquals(checkout.codFee(), "₹30");
        Assert.assertEquals(checkout.amountToPay(), "₹278");
    }

    @DataProvider(name = "invalidCheckout")
    public Object[][] invalidCheckout() {
        return JsonDataReader.asDataProvider("checkout_validation.json");
    }

    @Test(
        dataProvider = "invalidCheckout",
        groups = { "regression" },
        description = "Invalid details show a field error"
    )
    public void checkoutValidation(Map<String, String> row) {
        CheckoutPage checkout = openCheckoutWithUsbCable().fillDetails(
            row.get("name"),
            row.get("phone"),
            row.get("address"),
            row.get("pincode")
        );
        if (!row.get("payment").isEmpty()) {
            checkout.selectPayment(row.get("payment"));
        }
        checkout.tapPlaceOrder();
        Assert.assertEquals(
            checkout.errorFor(row.get("errorField")),
            row.get("expectedError"),
            "Case: " + row.get("case")
        );
    }
}
