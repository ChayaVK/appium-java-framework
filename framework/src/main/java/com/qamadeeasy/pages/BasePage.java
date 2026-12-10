package com.qamadeeasy.pages;

import com.qamadeeasy.config.ConfigReader;
import com.qamadeeasy.driver.DriverManager;
import com.qamadeeasy.reports.ExtentManager;
import com.qamadeeasy.utils.Gestures;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.HasOnScreenKeyboard;
import io.appium.java_client.HidesKeyboard;
import java.time.Duration;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Common actions every page needs: find, tap, type, read text, wait and scroll.
 * Every screen in the app gives its elements an automation ID, so most locators are
 * AppiumBy.accessibilityId("..."), which works the same way on Android and iOS.
 */
public abstract class BasePage {

    // #region core
    private static final Logger LOG = LogManager.getLogger(BasePage.class);

    protected final AppiumDriver driver;
    protected final WebDriverWait wait;

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(ConfigReader.getInt("timeout.seconds"))
        );
    }

    /** Locator for an automation ID. */
    protected By id(String automationId) {
        return AppiumBy.accessibilityId(automationId);
    }

    /** Waits until the element is visible, then returns it. */
    protected WebElement find(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement find(String automationId) {
        return find(id(automationId));
    }

    /** Writes one step to the log file and the HTML report. */
    protected void step(String message) {
        LOG.info(message);
        ExtentManager.step(message);
    }

    protected void tap(String automationId) {
        step("Tap " + automationId);
        wait.until(ExpectedConditions.elementToBeClickable(id(automationId))).click();
    }

    /** Clears a text box, types the text and closes the keyboard. */
    protected void type(String automationId, String text) {
        // Never write a password into a log or a report
        String shown = automationId.contains("password") ? "********" : text;
        step("Type '" + shown + "' into " + automationId);
        WebElement box = find(automationId);
        box.clear();
        box.sendKeys(text);
        hideKeyboard();
    }

    protected String text(String automationId) {
        return find(automationId).getText();
    }
    // #endregion

    // #region checks
    /** True if the element appears within the given number of seconds. */
    protected boolean isVisible(String automationId, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds)).until(
                ExpectedConditions.visibilityOfElementLocated(id(automationId))
            );
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean isEnabled(String automationId) {
        return find(automationId).isEnabled();
    }

    /** Waits until an element's text equals the expected value. */
    protected void waitForText(String automationId, String expected) {
        wait.until(ExpectedConditions.textToBe(id(automationId), expected));
    }
    // #endregion

    // #region keyboard
    /** Closes the on-screen keyboard if it is open. */
    public void hideKeyboard() {
        if (!(driver instanceof HasOnScreenKeyboard keyboard)) {
            return;
        }
        if (!keyboard.isKeyboardShown()) {
            return;
        }
        if (ConfigReader.isAndroid()) {
            ((HidesKeyboard) driver).hideKeyboard();
            return;
        }
        // iPhones have no "hide keyboard" key, so tap the keyboard's Done or Return key.
        List<WebElement> keys = driver.findElements(
            AppiumBy.iOSClassChain(
                "**/XCUIElementTypeKeyboard/**/XCUIElementTypeButton"
                    + "[`name == 'Done' OR name == 'done'"
                    + " OR name == 'Return' OR name == 'return'`]"
            )
        );
        if (!keys.isEmpty()) {
            keys.get(0).click();
        }
        // The keyboard slides away with an animation; wait until it has gone,
        // so the next tap does not land on the keyboard while it is still moving.
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3)).until(
                d -> !keyboard.isKeyboardShown()
            );
        } catch (TimeoutException e) {
            // Still open (no Done/Return key on this keyboard): carry on,
            // the next scroll usually closes it
        }
    }
    // #endregion

    // #region scroll
    /**
     * Scrolls until the element is well inside the screen (at most maxSwipes each way).
     * "Displayed" alone is not enough: an element at the very bottom edge can count as
     * displayed while a tap on it misses, so we also check its position.
     * The element may be below the screen (scroll down) or above it (scroll up). When the
     * position is unknown, we scroll down first, then up. If the element stays in the same
     * place after a swipe, the screen cannot scroll further, so that is as good as it gets.
     */
    protected WebElement scrollTo(String automationId, int maxSwipes) {
        int screenHeight = driver.manage().window().getSize().getHeight();
        int top = (int) (screenHeight * 0.12);
        int bottom = (int) (screenHeight * 0.85);
        Integer lastY = null;
        for (int i = 0; i <= 2 * maxSwipes; i++) {
            List<WebElement> found = driver.findElements(id(automationId));
            boolean goUp = i > maxSwipes; // not found going down: try going up
            if (!found.isEmpty()) {
                Rectangle r = found.get(0).getRect();
                boolean wellInside = r.getY() > top && r.getY() + r.getHeight() < bottom;
                boolean displayed = found.get(0).isDisplayed();
                if (displayed && (wellInside || (lastY != null && lastY == r.getY()))) {
                    return found.get(0);
                }
                lastY = r.getY();
                goUp = r.getY() <= top; // above the screen (iOS lists off-screen rows)
            }
            if (goUp) {
                Gestures.scrollUp(driver);
            } else {
                Gestures.scrollDown(driver);
            }
        }
        throw new TimeoutException(
            "Element '" + automationId + "' not found after " + 2 * maxSwipes + " swipes"
        );
    }
    // #endregion
}
