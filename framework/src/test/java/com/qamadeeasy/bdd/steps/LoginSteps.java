package com.qamadeeasy.bdd.steps;

import com.qamadeeasy.bdd.context.TestContext;
import com.qamadeeasy.config.ConfigReader;
import com.qamadeeasy.pages.LoginPage;
import com.qamadeeasy.pages.ProductsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/** Steps about logging in. Each method is the Java code behind one step line. */
public class LoginSteps {

    // #region constructor
    private final TestContext context;

    // PicoContainer passes in this scenario's context
    public LoginSteps(TestContext context) {
        this.context = context;
    }
    // #endregion

    // #region steps
    @Given("the login screen is open")
    public void theLoginScreenIsOpen() {
        context.loginPage = new LoginPage();
        Assert.assertTrue(context.loginPage.isOpen(), "Login screen did not open");
    }

    @When("I log in as {string} with password {string}")
    public void iLogInAs(String username, String password) {
        context.loginPage.loginExpectingError(username, password); // types and taps Login
    }

    @Then("I see the products screen with {int} products")
    public void iSeeTheProductsScreen(int count) {
        context.productsPage = new ProductsPage();
        Assert.assertTrue(context.productsPage.isOpen(), "Products screen did not open");
        String expected = "Showing " + count + " products";
        Assert.assertEquals(context.productsPage.productCountText(), expected);
    }

    @Then("I see the login error {string}")
    public void iSeeTheLoginError(String expected) {
        Assert.assertEquals(context.loginPage.errorMessage(), expected);
    }
    // #endregion

    // #region shortcut
    @Given("I am logged in as the practice user")
    public void iAmLoggedInAsThePracticeUser() {
        LoginPage login = new LoginPage();
        Assert.assertTrue(login.isOpen(), "Login screen did not open");
        context.productsPage = login.loginAs(
            ConfigReader.get("app.username"),
            ConfigReader.get("app.password")
        );
        Assert.assertTrue(context.productsPage.isOpen(), "Products screen did not open");
    }
    // #endregion
}
