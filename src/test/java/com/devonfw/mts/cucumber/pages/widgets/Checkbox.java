package com.devonfw.mts.cucumber.pages.widgets;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Checkbox extends Widget {

    public static final String SQUARE_SELECTOR = ".mat-checkbox-inner-container";
    private static final String INPUT_SELECTOR = ".mat-checkbox-input";

    public Checkbox(String selector, Page page) {
        super(selector, page);
    }

    @Override
    public void click() {
        Locator square = locator().locator(SQUARE_SELECTOR);
        clickViaJavascript(square);
    }

    public void select(boolean selected) {
        String checked = locator().locator(INPUT_SELECTOR).getAttribute("aria-checked");
        if (selected != Boolean.parseBoolean(checked)) {
            click();
        }
    }
}