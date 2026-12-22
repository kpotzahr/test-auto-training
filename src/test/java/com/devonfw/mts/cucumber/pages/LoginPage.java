package com.devonfw.mts.cucumber.pages;

import com.devonfw.mts.cucumber.data.CukesUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LoginPage {
    private static final String USERNAME_SELECTOR = "[name='username']";
    private static final String PASSWORD_SELECTOR = "[name='password']";
    private static final String LOGIN_SELECTOR = "[name='submitLogin']";

    @Autowired
    private WidgetHelper helper;

    public void login(CukesUser user) {
        helper.inputfield(USERNAME_SELECTOR).enter(user.getUsername());
        helper.inputfield(PASSWORD_SELECTOR).enter(user.getPassword());
        helper.widget(LOGIN_SELECTOR).click();
    }
}