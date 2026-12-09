package com.qamadeeasy.testng.ch11;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

// #region login
public class LoginTests extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "A valid user lands on Products")
    public void validLogin() {
        loginAsQaUser();
        Assert.assertEquals(waitFor("product_count").getText(), "Showing 10 products");
        Assert.assertEquals(waitFor("screen_title").getText(), "Products");
    }

    @DataProvider(name = "badLogins")
    public Object[][] badLogins() {
        return new Object[][]{
                {"lockeduser", "Pass@123", "locked"},
                {"qauser", "WrongPass1", "invalid"},
                {"nobody", "Whatever1", "invalid"},
        };
    }

    @Test(groups = "regression", dataProvider = "badLogins",
            description = "Bad logins show the right error")
    public void invalidLogin(String username, String password, String errorWord) {
        login(username, password);
        String error = waitFor("login_error").getText();
        Assert.assertTrue(error.toLowerCase().contains(errorWord), "Error was: " + error);
    }
}
// #endregion
