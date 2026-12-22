package com.devonfw.mts.cucumber.pages.widgets;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Widget {
    private final Page page;
    private final String selector;

    public Widget(String selector, Page page) {
        this.page = page;
        this.selector = selector;
    }

    public void click() {
        locator().click();
    }

    protected void clickViaJavascript(Locator locator) {
        scrollTo(locator);
        locator.evaluate("element => element.click()");
    }

    protected void scrollTo(Locator locator) {
        locator.evaluate("element => element.scrollIntoView()");
    }

    public boolean isEnabled() {
        return locator().isEnabled();
    }

    public Locator locator() {
        return page.locator(selector);
    }

    public String getText() {
        return locator().textContent();
    }
}