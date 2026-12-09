package com.qamadeeasy.bdd.steps;

import com.qamadeeasy.bdd.context.Products;
import com.qamadeeasy.bdd.context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class ProductSteps {

    private final TestContext context;

    public ProductSteps(TestContext context) {
        this.context = context;
    }

    // #region search
    @When("I search for {string}")
    public void iSearchFor(String term) {
        context.productsPage.search(term);
    }

    @Then("the product count says {string}")
    public void theProductCountSays(String expected) {
        Assert.assertEquals(context.productsPage.productCountText(), expected);
    }
    // #endregion

    // #region sort
    @When("I sort the products by price from low to high")
    public void iSortByPriceLowToHigh() {
        context.productsPage.tapSort(); // the first tap sorts by price, low to high
    }

    @Then("the sort label says {string}")
    public void theSortLabelSays(String expected) {
        Assert.assertEquals(context.productsPage.sortLabel(), expected);
    }

    @Then("{string} is shown above {string}")
    public void isShownAbove(String upper, String lower) {
        int upperY = context.productsPage.priceY(Products.idOf(upper));
        int lowerY = context.productsPage.priceY(Products.idOf(lower));
        Assert.assertTrue(upperY < lowerY, upper + " is not above " + lower);
    }
    // #endregion
}
