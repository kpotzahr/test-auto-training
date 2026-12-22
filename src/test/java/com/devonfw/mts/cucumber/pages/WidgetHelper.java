package com.devonfw.mts.cucumber.pages;

import com.devonfw.mts.cucumber.pages.widgets.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WidgetHelper {
    @Autowired
    private BrowserAccess browserAccess;

    public Widget widget(String selector) {
        return new Widget(selector, browserAccess.page());
    }

    public Button button(String selector) {
        return new Button(selector, browserAccess.page());
    }

    public Inputfield inputfield(String selector) {
        return new Inputfield(selector, browserAccess.page());
    }

    public Checkbox checkbox(String selector) {
        return new Checkbox(selector, browserAccess.page());
    }

    public Snackbar snackbar() {
        return new Snackbar(browserAccess.page());
    }
}