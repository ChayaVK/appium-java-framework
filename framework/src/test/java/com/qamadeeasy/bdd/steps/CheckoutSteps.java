package com.qamadeeasy.bdd.steps;

import com.qamadeeasy.bdd.context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.Map;
import org.testng.Assert;

public class CheckoutSteps {

    private final TestContext context;

    public CheckoutSteps(TestContext context) {
        this.context = context;
    }

    @Given("I go to checkout")
    public void iGoToCheckout() {
        context.checkoutPage = context.productsPage.openCart().checkout();
    }

    // #region details
    @When("I fill in the delivery details:")
    public void iFillInTheDeliveryDetails(Map<String, String> details) { // 2-column table
        context.checkoutPage.fillDetails(
            details.get("name"),
            details.get("phone"),
            details.get("address"),
            details.get("pincode")
        );
    }
    // #endregion

    // #region payment
    @When("I choose to pay by {string}")
    public void iChooseToPayBy(String payment) {
        context.checkoutPage.selectPayment(payment);
    }

    @When("I place the order paying by {string}")
    public void iPlaceTheOrderPayingBy(String payment) {
        context.orderPage = context.checkoutPage.selectPayment(payment).placeOrder();
    }

    @When("I tap Place order")
    public void iTapPlaceOrder() {
        context.checkoutPage.tapPlaceOrder();
    }
    // #endregion

    // #region results
    @Then("I see this message:")
    public void iSeeThisMessage(String message) { // the doc string between the """ lines
        Assert.assertTrue(context.orderPage.isOpen(), "Order success screen did not open");
        Assert.assertEquals(context.orderPage.message(), message.trim());
    }

    @Then("the order amount is {string}")
    public void theOrderAmountIs(String expected) {
        Assert.assertEquals(context.orderPage.amountText(), expected);
    }

    @Then("the cash on delivery fee is {string}")
    public void theCashOnDeliveryFeeIs(String expected) {
        Assert.assertEquals(context.checkoutPage.codFee(), expected);
    }

    @Then("the amount to pay is {string}")
    public void theAmountToPayIs(String expected) {
        Assert.assertEquals(context.checkoutPage.amountToPay(), expected);
    }

    @Then("the {word} error says {string}")
    public void theErrorSays(String field, String expected) {
        Assert.assertEquals(context.checkoutPage.errorFor(field), expected);
    }
    // #endregion
}
