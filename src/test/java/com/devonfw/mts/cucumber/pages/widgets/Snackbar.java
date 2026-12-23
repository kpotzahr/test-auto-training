package com.devonfw.mts.cucumber.pages.widgets;

import com.microsoft.playwright.Page;

public class Snackbar extends Widget {
    private static final String MESSAGE_SELECTOR = ".mat-simple-snackbar";

    public Snackbar(Page page) {
        super(".mat-snack-bar-container", page);
    }

    public boolean containsMessage(String messagePart) {
        locator().waitFor();
        return getMessage().contains(messagePart);
    }

    private String getMessage() {
        String message = locator().locator(MESSAGE_SELECTOR).textContent();
        return null == message ? "" : message;
    }
}