package com.devonfw.mts.cucumber.pages;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HomePage {
    private static final String LOGIN_BUTTON_SELECTOR = "[name='login']";
    private static final String BOOK_TABLE_SELECTOR = "a[routerlink='/bookTable']";

    @Autowired
    private WidgetHelper helper;

    @Autowired
    private BrowserAccess browserAccess;

    @Value("${mythaistar.url:http://localhost:8081}")
    private String homepageUrl;


    public void open() {
        browserAccess.page().navigate(homepageUrl);
    }

    public void openBookingSection() {
        helper.widget(BOOK_TABLE_SELECTOR).click();
    }

    public void openLogin() {
        helper.widget(LOGIN_BUTTON_SELECTOR).click();
    }

    public void waitForDisplayedLoginName(String expectedName) {
        browserAccess.page().locator(
                "//div//span[contains(@class, 'forDesktop')][contains(text(), '" + expectedName + "')]")
                .waitFor();
    }
}