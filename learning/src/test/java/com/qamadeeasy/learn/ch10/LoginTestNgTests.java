package com.qamadeeasy.learn.ch10;

import com.qamadeeasy.learn.LearnBase;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

/** TestNG features: groups, descriptions, data providers and soft assertions. */
public class LoginTestNgTests extends LearnBase {

    @Test(groups = {"smoke"}, description = "The practice user can log in")
    public void validLogin() {
        login();
        Assert.assertEquals(el("product_count").getText(), "Showing 10 products");
    }

    /** Each row is one run of the test: username, password, expected error. */
    @DataProvider(name = "badLogins")
    public Object[][] badLogins() {
        return new Object[][] {
                {"qauser", "wrong", "Invalid username or password"},
                {"", "Pass@123", "Username is required"},
                {"qauser", "", "Password is required"},
                {"lockeduser", "Pass@123", "This account is locked. Please contact support"},
        };
    }

    @Test(dataProvider = "badLogins", groups = {"regression"}, description = "Wrong details show the right error")
    public void invalidLogin(String username, String password, String expectedError) {
        if (!username.isEmpty()) {
            el("username_input").sendKeys(username);
        }
        if (!password.isEmpty()) {
            el("password_input").sendKeys(password);
        }
        closeKeyboard();
        el("login_button").click();
        String error = el("login_error").getText();
        System.out.println("[" + username + " / " + password + "] -> " + error);
        Assert.assertEquals(error, expectedError);
    }

    @Test(groups = {"regression"}, description = "Soft assertions check everything, then report all failures together")
    public void productDetailsWithSoftAssert() {
        login();
        scrollTo("product_name_2", 6).click();   // Smart Watch is lower in the list (sorted A to Z)
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(el("details_name").getText(), "Smart Watch", "name");
        soft.assertEquals(el("details_price").getText(), "₹3,999", "price");
        soft.assertEquals(el("qty_value").getText(), "1", "quantity");
        System.out.println("Checked: " + el("details_name").getText() + ", " + el("details_price").getText());
        soft.assertAll();   // without this line, soft assertion failures are never reported
    }
}
