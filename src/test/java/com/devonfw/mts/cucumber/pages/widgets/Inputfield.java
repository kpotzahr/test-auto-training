package com.devonfw.mts.cucumber.pages.widgets;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;

public class Inputfield extends Widget {
    public Inputfield(String selector, Page page) {
        super(selector, page);
    }

    public void enter(String text) {
        try {
            locator().fill(text);
        } catch (PlaywrightException exc) {
            // number inputs refuse non-numeric text; set it via javascript so the field ends up
            // empty, just like if the characters had been typed and discarded by the browser
            locator().evaluate("(element, value) => { element.value = value;"
                    + " element.dispatchEvent(new Event('input', { bubbles: true }));"
                    + " element.dispatchEvent(new Event('change', { bubbles: true })); }", text);
        }
    }

    public String getDisplayedText() {
        String value = locator().inputValue();
        return (null == value || value.isEmpty()) ? getText() : value;
    }
}