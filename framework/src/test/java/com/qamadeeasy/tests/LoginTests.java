package com.qamadeeasy.tests;

import com.qamadeeasy.pages.LoginPage;
import com.qamadeeasy.pages.ProductsPage;
import com.qamadeeasy.utils.JsonDataReader;
import java.util.Map;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    // #region valid
    @Test(
        groups = { "smoke", "regression" },
        description = "Valid user logs in and sees the products screen"
    )
    public void validUserCanLogIn() {
        ProductsPage products = loginAsQaUser();
        Assert.assertEquals(products.productCountText(), "Showing 10 products");
    }
    // #endregion

    // #region data
    @DataProvider(name = "invalidLogins")
    public Object[][] invalidLogins() {
        return JsonDataReader.asDataProvider("invalid_logins.json");
    }

    @Test(
        dataProvider = "invalidLogins",
        groups = { "regression" },
        description = "Wrong or missing details show the right error"
    )
    public void invalidLoginShowsError(Map<String, String> row) {
        LoginPage login = new LoginPage();
        Assert.assertTrue(login.isOpen());
        login.loginExpectingError(row.get("username"), row.get("password"));
        Assert.assertEquals(
            login.errorMessage(),
            row.get("expectedError"),
            "Case: " + row.get("case")
        );
    }
    // #endregion

    @Test(groups = { "regression" }, description = "Locked account cannot log in")
    public void lockedUserCannotLogIn() {
        LoginPage login = new LoginPage();
        Assert.assertTrue(login.isOpen());
        login.loginExpectingError("lockeduser", "Pass@123");
        Assert.assertEquals(
            login.errorMessage(),
            "This account is locked. Please contact support"
        );
    }

    @Test(
        groups = { "regression" },
        description = "Show password toggle changes the password visibility"
    )
    public void showPasswordToggle() {
        LoginPage login = new LoginPage();
        Assert.assertTrue(login.isOpen());
        Assert.assertEquals(login.passwordVisibility(), "Password is hidden");
        login.toggleShowPassword();
        Assert.assertEquals(login.passwordVisibility(), "Password is visible");
    }
}
