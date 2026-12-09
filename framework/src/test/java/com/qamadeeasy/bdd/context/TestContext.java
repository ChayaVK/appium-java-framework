package com.qamadeeasy.bdd.context;

import com.qamadeeasy.pages.CartPage;
import com.qamadeeasy.pages.CheckoutPage;
import com.qamadeeasy.pages.LoginPage;
import com.qamadeeasy.pages.OrderSuccessPage;
import com.qamadeeasy.pages.ProductsPage;

/**
 * What the steps of ONE scenario share: the screen the scenario is on.
 * PicoContainer creates a fresh TestContext for every scenario and hands the same one
 * to every step class that asks for it in its constructor.
 */
public class TestContext {

    // #region fields
    public LoginPage loginPage;
    public ProductsPage productsPage;
    public CartPage cartPage;
    public CheckoutPage checkoutPage;
    public OrderSuccessPage orderPage;
    // #endregion
}
