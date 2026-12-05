package com.qamadeeasy.interview;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.remote.SupportsRotation;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

/** Module 1 and 2: the code shown in Episodes 4, 8, 9, 11 and 13. */
public class MobileBasicsTests extends InterviewBase {

    /** Episode 4: send the app to the background, bring it back, and check the data is still there. */
    @Test
    public void ep04_backgroundKeepsTheCart() {
        login();
        el("add_to_cart_5").click();   // the list is sorted A to Z: Bluetooth Speaker (5) and Phone Stand (4) come first
        el("add_to_cart_4").click();
        String before = el("cart_badge").getText();
        Assert.assertEquals(before, "2");

        // --- Episode 4 code ---
        ((InteractsWithApps) driver).runAppInBackground(Duration.ofSeconds(5));
        Assert.assertEquals(el("cart_badge").getText(), before);
        // ---
        System.out.println("Cart badge before and after the background: " + before);
    }

    /** Episode 8: rotate the screen and check the typed text is still there. */
    @Test
    public void ep08_rotationKeepsTypedText() {
        openFromMenu("menu_forms");
        el("form_text_input").sendKeys("Asha");
        closeKeyboard();

        // --- Episode 8 code ---
        ((SupportsRotation) driver).rotate(ScreenOrientation.LANDSCAPE);
        Assert.assertEquals(el("form_text_input").getText(), "Asha");
        // ---
        System.out.println("Orientation: " + ((SupportsRotation) driver).getOrientation() + ", text: " + el("form_text_input").getText());
        ((SupportsRotation) driver).rotate(ScreenOrientation.PORTRAIT);
    }

    /** Episode 9: type, check whether the keyboard is shown, hide it, then tap the next button. */
    @Test
    public void ep09_hideKeyboardBeforeTapping() {
        openFromMenu("menu_forms");
        WebElement phone = el("form_text_input");
        WebElement continueButton = scrollTo("submit_form_button", 3);
        phone = el("form_text_input");

        // --- Episode 9 code (Android) ---
        phone.sendKeys("98765 43210");
        if (android) {
            AndroidDriver driver = (AndroidDriver) this.driver;
            if (driver.isKeyboardShown()) {
                driver.hideKeyboard();
            }
        } else {
            closeKeyboard();   // iOS: tap the keyboard's Done / Return key
        }
        continueButton.click();
        // ---
        Assert.assertFalse(android ? ((AndroidDriver) driver).isKeyboardShown() : ((IOSDriver) driver).isKeyboardShown());
        System.out.println("Form result: " + el("form_result").getText());
    }

    /** Episode 11: open a deep link from the command line, logged in and logged out. */
    @Test
    public void ep11_deepLinkOpensTheProduct() throws Exception {
        // Logged out, app not running: the link starts the app on the login screen; after login it opens the product
        ((InteractsWithApps) driver).terminateApp(APP_ID);
        openLink("qmeshop://product/2");
        el("username_input");
        login2();
        Assert.assertEquals(el("details_name").getText(), "Smart Watch");
        System.out.println("Logged out, then login: " + el("details_name").getText());

        // Logged in: the link opens the product straight away
        el("back_button").click();
        openLink("qmeshop://product/5");
        Assert.assertEquals(el("details_name").getText(), "Bluetooth Speaker");
        System.out.println("Logged in: " + el("details_name").getText());
    }

    private void login2() {
        el("username_input").sendKeys("qauser");
        el("password_input").sendKeys("Pass@123");
        closeKeyboard();
        el("login_button").click();
    }

    private void openLink(String link) throws Exception {
        ProcessBuilder pb = android
                // --- Episode 11 code (Android) ---
                ? new ProcessBuilder("adb", "shell", "am", "start", "-a", "android.intent.action.VIEW", "-d", "\"" + link + "\"")
                // --- Episode 11 code (iOS simulator) ---
                : new ProcessBuilder("xcrun", "simctl", "openurl", "booted", link);
        Process p = pb.inheritIO().start();
        Assert.assertEquals(p.waitFor(), 0);
        if (!android) {
            // iOS asks "Open in QAMadeEasy Shop?" the first time
            try {
                new org.openqa.selenium.support.ui.WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.alertIsPresent()).accept();
            } catch (Exception ignored) {
                // no dialog this time
            }
        }
    }

    /** Episode 43: the page factory page object logs in on both platforms. */
    @Test
    public void ep43_pageFactoryLogin() {
        new PageFactoryLoginPage(driver, this::closeKeyboard).login("qauser", "Pass@123");
        System.out.println("Page factory login: " + el("product_count").getText());
    }

    /** Episode 13: push a test photo onto the device instead of using the camera. */
    @Test
    public void ep13_pushATestPhoto() throws Exception {
        if (!android) throw new SkipException("pushFile to the gallery is shown for Android");
        Path dir = Path.of("testdata");
        Files.createDirectories(dir);
        Path img = dir.resolve("id_card.jpg");
        java.awt.image.BufferedImage card = new java.awt.image.BufferedImage(320, 200, java.awt.image.BufferedImage.TYPE_INT_RGB);
        javax.imageio.ImageIO.write(card, "jpg", img.toFile());

        // --- Episode 13 code ---
        File photo = new File("testdata/id_card.jpg");
        ((AndroidDriver) driver).pushFile("/sdcard/Download/id_card.jpg", photo);
        // ---

        byte[] back = ((AndroidDriver) driver).pullFile("/sdcard/Download/id_card.jpg");
        Assert.assertEquals(back.length, Files.size(img));
        System.out.println("Pushed and read back " + back.length + " bytes");
    }
}
