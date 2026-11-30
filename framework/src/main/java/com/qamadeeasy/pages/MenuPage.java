package com.qamadeeasy.pages;

/** The menu: links to the practice screens, About and Logout. */
public class MenuPage extends BasePage {

    public String welcomeText() {
        return text("welcome_text");
    }

    public FormsPage openForms() {
        tap("menu_forms");
        return new FormsPage();
    }

    public GesturesPage openGestures() {
        tap("menu_gestures");
        return new GesturesPage();
    }

    public LongListPage openLongList() {
        tap("menu_long_list");
        return new LongListPage();
    }

    public AlertsPage openAlerts() {
        tap("menu_alerts");
        return new AlertsPage();
    }

    public WebViewPage openWebView() {
        tap("menu_webview");
        return new WebViewPage();
    }

    public String openAboutAndReadVersion() {
        tap("menu_about");
        return text("app_version");
    }

    public LoginPage logout() {
        tap("logout_button");
        return new LoginPage();
    }
}
