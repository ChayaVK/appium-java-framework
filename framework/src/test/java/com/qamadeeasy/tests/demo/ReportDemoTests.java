package com.qamadeeasy.tests.demo;

import com.qamadeeasy.pages.ProductsPage;
import com.qamadeeasy.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Fails on purpose, to show what a failure looks like in the log, the HTML report
 * and the screenshots folder. It is not part of smoke.xml or regression.xml.
 * Run it with: mvn test -Dsuite=demo.xml
 */
public class ReportDemoTests extends BaseTest {

    // #region demo
    @Test(description = "Fails on purpose: expects 2 watches, the app has 1")
    public void productCountDemo() {
        ProductsPage products = loginAsQaUser();
        products.search("watch");
        Assert.assertEquals(products.productCountText(), "Showing 2 products");
    }
    // #endregion
}
