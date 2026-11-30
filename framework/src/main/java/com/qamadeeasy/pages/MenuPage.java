package com.qamadeeasy.pages;

/** The menu: links to the practice screens, About and Logout. */
public class MenuPage extends BasePage {

    private static final String WELCOME_TEXT = "welcome_text";
    private static final String MENU_FORMS = "menu_forms";
    private static final String MENU_GESTURES = "menu_gestures";
    private static final String MENU_LONG_LIST = "menu_long_list";
    private static final String MENU_ALERTS = "menu_alerts";
    private static final String MENU_WEBVIEW = "menu_webview";
    private static final String MENU_ABOUT = "menu_about";
    private static final String APP_VERSION = "app_version";
    private static final String LOGOUT_BUTTON = "logout_button";

    public String welcomeText() {
        return text(WELCOME_TEXT);
    }

    public FormsPage openForms() {
        tap(MENU_FORMS);
        return new FormsPage();
    }

    public GesturesPage openGestures() {
        tap(MENU_GESTURES);
        return new GesturesPage();
    }

    public LongListPage openLongList() {
        tap(MENU_LONG_LIST);
        return new LongListPage();
    }

    public AlertsPage openAlerts() {
        tap(MENU_ALERTS);
        return new AlertsPage();
    }

    public WebViewPage openWebView() {
        tap(MENU_WEBVIEW);
        return new WebViewPage();
    }

    public String openAboutAndReadVersion() {
        tap(MENU_ABOUT);
        return text(APP_VERSION);
    }

    public LoginPage logout() {
        tap(LOGOUT_BUTTON);
        return new LoginPage();
    }
}
