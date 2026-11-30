package com.qamadeeasy.pages;

/** The first screen of the app: username, password and the Login button. */
public class LoginPage extends BasePage {

    private static final String TITLE = "login_title";
    private static final String USERNAME = "username_input";
    private static final String PASSWORD = "password_input";
    private static final String LOGIN_BUTTON = "login_button";
    private static final String ERROR = "login_error";
    private static final String SHOW_PASSWORD = "show_password_toggle";
    private static final String PASSWORD_VISIBILITY = "password_visibility";

    public boolean isOpen() {
        return isVisible(TITLE, 20);
    }

    public LoginPage enterUsername(String username) {
        type(USERNAME, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(PASSWORD, password);
        return this;
    }

    /** Taps Login and expects the products screen to open. */
    public ProductsPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        tap(LOGIN_BUTTON);
        return new ProductsPage();
    }

    /** Taps Login and expects to stay on this screen with an error. */
    public LoginPage loginExpectingError(String username, String password) {
        if (!username.isEmpty()) {
            enterUsername(username);
        }
        if (!password.isEmpty()) {
            enterPassword(password);
        }
        tap(LOGIN_BUTTON);
        return this;
    }

    public String errorMessage() {
        return text(ERROR);
    }

    public LoginPage toggleShowPassword() {
        tap(SHOW_PASSWORD);
        return this;
    }

    /** "Password is hidden" or "Password is visible". */
    public String passwordVisibility() {
        return text(PASSWORD_VISIBILITY);
    }
}
