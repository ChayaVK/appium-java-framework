package com.qamadeeasy.interview;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.SupportsContextSwitching;
import io.appium.java_client.screenrecording.CanRecordScreen;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Base64;
import java.util.List;
import java.util.Map;

/** Module 4: the code shown in Episodes 34, 36, 37, 38, 39 and 41. */
public class AppiumAdvancedTests extends InterviewBase {

    /** Episode 34: switch into the web view, use a CSS selector, switch back. */
    @Test
    public void ep34_webViewContext() {
        openFromMenu("menu_webview");
        SupportsContextSwitching contexts = (SupportsContextSwitching) driver;
        String web = new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> contexts.getContextHandles().stream()
                .filter(c -> c.startsWith("WEBVIEW")).findFirst().orElse(null));
        System.out.println("Contexts: " + contexts.getContextHandles());
        if (android) {
            Assert.assertEquals(web, "WEBVIEW_com.qamadeeasy.shop");
        }

        // --- Episode 34 code ---
        contexts.context(web);   // on Android: "WEBVIEW_com.qamadeeasy.shop"
        String title = driver.findElement(By.cssSelector("#web-title")).getText();
        contexts.context("NATIVE_APP");
        // ---
        Assert.assertEquals(title, "Welcome to the web view");
        Assert.assertEquals(el("webview_native_label").getText(), "Native text above the web view");
        System.out.println("Web title: " + title);
    }

    /** Episode 36: the fixed test OTP in the practice app. */
    @Test
    public void ep36_otpLogin() {
        openFromMenu("menu_practice");
        WebElement otpField = scrollTo("otp_input", 3);
        // --- Episode 36 code ---
        String otp = "111111";   // fixed code for test numbers, test environment only
        otpField.sendKeys(otp);
        // ---
        closeKeyboard();
        scrollTo("verify_otp_button", 3).click();
        Assert.assertEquals(el("otp_result").getText(), "OTP verified");

        el("otp_input").clear();
        el("otp_input").sendKeys("123456");
        closeKeyboard();
        el("verify_otp_button").click();
        Assert.assertEquals(el("otp_result").getText(), "Wrong code, please try again");
        System.out.println("Fixed code accepted, wrong code rejected");
    }

    /** Episode 37: fingerprint on the Android emulator, Face ID on the iOS simulator. */
    @Test
    public void ep37_biometricLogin() {
        if (android && !"true".equals(System.getProperty("fingerprint.enrolled"))) {
            throw new SkipException("Run with -Dfingerprint.enrolled=true after FingerprintSetup has added a fingerprint");
        }
        if (!android) {
            // --- Episode 37 code (iOS): turn on Face ID enrollment once ---
            driver.executeScript("mobile: enrollBiometric", Map.of("isEnabled", true));
        }
        openFromMenu("menu_practice");
        scrollTo("biometric_login_button", 4).click();
        sleep(2000);
        if (!android) acceptAlertIfShown();   // first use: "Do you want to allow QAMadeEasy Shop to use Face ID?"
        if (android) {
            // --- Episode 37 code (Android) ---
            ((AndroidDriver) driver).fingerPrint(2);   // not enrolled: no match
            sleep(1500);
            Assert.assertNotEquals(textIfPresent("biometric_result"), "Biometric login successful");
            ((AndroidDriver) driver).fingerPrint(1);   // enrolled finger: match
            // ---
        } else {
            // --- Episode 37 code (iOS) ---
            driver.executeScript("mobile: sendBiometricMatch",
                    Map.of("type", "faceId", "match", true));
            // ---
        }
        wait.until(ExpectedConditions.textToBe(AppiumBy.accessibilityId("biometric_result"), "Biometric login successful"));
        System.out.println("Biometric result: " + el("biometric_result").getText());
        if (!android) {
            // A face that does not match: the user stays logged out
            ((io.appium.java_client.InteractsWithApps) driver).terminateApp(APP_ID);
            ((io.appium.java_client.InteractsWithApps) driver).activateApp(APP_ID);
            openFromMenu("menu_practice");
            scrollTo("biometric_login_button", 4).click();
            sleep(2000);
            driver.executeScript("mobile: sendBiometricMatch",
                    Map.of("type", "faceId", "match", false));
            sleep(2000);
            List<WebElement> cancel = driver.findElements(AppiumBy.accessibilityId("Cancel"));
            if (!cancel.isEmpty()) cancel.get(0).click();
            sleep(1500);
            Assert.assertNotEquals(textIfPresent("biometric_result"), "Biometric login successful");
            System.out.println("No match: " + textIfPresent("biometric_result"));
        }
    }

    private void acceptAlertIfShown() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(6)).until(ExpectedConditions.alertIsPresent()).accept();
            sleep(1500);
        } catch (RuntimeException ignored) {
            // no alert this time
        }
    }

    private String textIfPresent(String id) {
        List<WebElement> f = driver.findElements(AppiumBy.accessibilityId(id));
        return f.isEmpty() ? "" : f.get(0).getText();
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    /** Episode 38: find an element by its picture with the images plugin. */
    @Test
    public void ep38_findByImage() throws Exception {
        login();
        // Save a small picture of the cart icon once (in a real project, you crop it from a screenshot)
        Path png = Path.of("images/cart_icon.png");
        Files.createDirectories(png.getParent());
        Rectangle r = el("cart_button").getRect();
        BufferedImage screen = ImageIO.read(new ByteArrayInputStream(driver.getScreenshotAs(OutputType.BYTES)));
        double scale = screen.getWidth() / (double) driver.manage().window().getSize().getWidth();
        BufferedImage icon = screen.getSubimage((int) (r.x * scale), (int) (r.y * scale), (int) (r.width * scale), (int) (r.height * scale));
        // The plugin compares at the screen size in points (an iPhone screenshot is 3 times larger), so save the icon at that size
        BufferedImage small = new BufferedImage(r.width, r.height, BufferedImage.TYPE_INT_RGB);
        small.createGraphics().drawImage(icon.getScaledInstance(r.width, r.height, java.awt.Image.SCALE_SMOOTH), 0, 0, null);
        ImageIO.write(small, "png", png.toFile());

        // --- Episode 38 code ---
        String cart = Base64.getEncoder().encodeToString(
                Files.readAllBytes(Path.of("images/cart_icon.png")));
        driver.findElement(AppiumBy.image(cart)).click();
        // ---
        el("empty_cart_message");
        System.out.println("Found the cart icon by image and opened the cart");
    }

    /** Episode 39: wait for the loader to disappear before checking the result. */
    @Test
    public void ep39_waitForLoader() {
        openFromMenu("menu_forms");
        scrollTo("load_data_button", 4).click();
        WebElement loader = el("loading_indicator");
        // --- Episode 39 code ---
        wait.until(ExpectedConditions.invisibilityOf(loader));
        // ---
        Assert.assertEquals(el("loaded_message").getText(), "Data loaded successfully");
        System.out.println("Loader gone, message: " + el("loaded_message").getText());
    }

    /** Episode 41: record the screen and collect the device log. */
    @Test
    public void ep41_recordingAndLogs() throws Exception {
        Files.createDirectories(Path.of("videos"));
        // --- Episode 41 code ---
        ((CanRecordScreen) driver).startRecordingScreen();
        login();   // ... test steps ...
        String video = ((CanRecordScreen) driver).stopRecordingScreen();
        Files.write(Path.of("videos/checkout.mp4"), Base64.getDecoder().decode(video));
        // ---
        long size = Files.size(Path.of("videos/checkout.mp4"));
        Assert.assertTrue(size > 1000, "video size " + size);
        System.out.println("Video saved: " + size + " bytes");

        String logType = android ? "logcat" : "syslog";
        // --- Episode 41 code ---
        List<LogEntry> logs = driver.manage().logs().get(logType).getAll();
        // ---
        Assert.assertFalse(logs.isEmpty());
        System.out.println(logType + " lines: " + logs.size());
    }
}
