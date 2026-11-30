package com.qamadeeasy.tour;

import com.qamadeeasy.config.ConfigReader;
import com.qamadeeasy.driver.DriverManager;
import com.qamadeeasy.pages.*;
import com.qamadeeasy.tests.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Not part of the framework: used only by the docs workflow to capture a screenshot and the page source
 * of every screen of the practice app, for the guide's pictures.
 */
public class ScreenTourTest extends BaseTest {

    private void shot(String name) {
        try {
            Path dir = Path.of("tour", ConfigReader.platform());
            Files.createDirectories(dir);
            Thread.sleep(700);
            byte[] png = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
            Files.write(dir.resolve(name + ".png"), png);
            Files.writeString(dir.resolve(name + ".xml"), DriverManager.getDriver().getPageSource());
        } catch (Exception e) {
            System.out.println("Could not capture " + name + ": " + e.getMessage());
        }
    }

    @Test
    public void tour() {
        LoginPage login = new LoginPage();
        login.isOpen();
        shot("01_login");
        login.loginExpectingError("qauser", "wrong");
        shot("02_login_error");
        ProductsPage products = login.loginAs("qauser", "Pass@123");
        products.isOpen();
        shot("03_products");
        ProductDetailsPage details = products.openProduct(2);
        details.increaseQuantity(1);
        shot("04_details");
        details.addToCart();
        shot("05_details_added");
        products = details.goBack();
        products.addToCart(5);
        shot("06_products_badge");
        CartPage cart = products.openCart();
        shot("07_cart");
        CheckoutPage checkout = cart.checkout();
        shot("08_checkout");
        checkout.tapPlaceOrder();
        checkout.errorFor("name");
        shot("09_checkout_errors");
        restartApp();
        products = new LoginPage().loginAs("qauser", "Pass@123");
        products.addToCart(2);
        checkout = products.openCart().checkout();
        checkout.fillDetails("Asha Rao", "9876543210", "12 MG Road, Bengaluru", "560001").selectPayment("upi");
        shot("10_checkout_filled");
        OrderSuccessPage done = checkout.placeOrder();
        done.isOpen();
        shot("11_order_success");
        MenuPage menu = done.continueShopping().openMenu();
        shot("12_menu");
        FormsPage forms = menu.openForms();
        shot("13_forms");
        forms.typeName("Ravi").toggleNotifications();
        shot("14_forms_filled");
        restartApp();
        menu = new LoginPage().loginAs("qauser", "Pass@123").openMenu();
        GesturesPage gestures = menu.openGestures();
        shot("15_gestures");
        restartApp();
        LongListPage list = new LoginPage().loginAs("qauser", "Pass@123").openMenu().openLongList();
        shot("16_long_list");
        restartApp();
        AlertsPage alerts = new LoginPage().loginAs("qauser", "Pass@123").openMenu().openAlerts();
        shot("17_alerts");
        alerts.showConfirmAlert();
        shot("18_alert_open");
        alerts.acceptAlert();
        restartApp();
        WebViewPage web = new LoginPage().loginAs("qauser", "Pass@123").openMenu().openWebView();
        web.nativeLabel();
        try { Thread.sleep(5000); } catch (InterruptedException ignored) { }
        shot("19_webview");
        try {
            web.switchToWebView();
            Path dir = Path.of("tour", ConfigReader.platform());
            Files.writeString(dir.resolve("19_webview_web_source.html"), DriverManager.getDriver().getPageSource());
            web.switchToNative();
        } catch (Exception e) {
            System.out.println("web view: " + e.getMessage());
        }
        restartApp();
        new LoginPage().loginAs("qauser", "Pass@123").openMenu().openAboutAndReadVersion();
        shot("20_about");
    }
}
