package com.qamadeeasy.bdd.steps;

import com.qamadeeasy.bdd.context.Products;
import com.qamadeeasy.bdd.context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;
import org.testng.Assert;

public class CartSteps {

    private final TestContext context;

    public CartSteps(TestContext context) {
        this.context = context;
    }

    // #region add
    @Given("the cart has {string}")
    @When("I add {string} to the cart")
    public void iAddToTheCart(String product) {
        context.productsPage.addToCart(Products.idOf(product));
    }

    @When("I add these products to the cart:")
    public void iAddTheseProducts(List<String> products) { // one table row per product
        for (String product : products) {
            context.productsPage.addToCart(Products.idOf(product));
        }
    }

    @When("I open the cart")
    public void iOpenTheCart() {
        context.cartPage = context.productsPage.openCart();
    }
    // #endregion

    // #region checks
    @Then("the delivery fee is {string}")
    public void theDeliveryFeeIs(String expected) {
        Assert.assertEquals(context.cartPage.delivery(), expected);
    }

    @Then("the subtotal is {string}")
    public void theSubtotalIs(String expected) {
        Assert.assertEquals(context.cartPage.subtotal(), expected);
    }

    @Then("the total is {string}")
    public void theTotalIs(String expected) {
        Assert.assertEquals(context.cartPage.total(), expected);
    }
    // #endregion

    @When("I remove {string} from the cart")
    public void iRemoveFromTheCart(String product) {
        context.cartPage.remove(Products.idOf(product));
    }

    @Then("the cart is empty")
    public void theCartIsEmpty() {
        Assert.assertTrue(context.cartPage.isEmpty(), "Empty cart message not shown");
    }
}
