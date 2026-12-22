package com.devonfw.mts.cucumber.pages;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WaiterPage {
    private static final String ORDERS_SELECTOR = "a[routerlink='/orders']";
    private static final String RESERVATIONS_SELECTOR = "a[routerlink='/reservations']";

    @Autowired
    private WidgetHelper helper;

    public void openOrdersSection() {
        helper.widget(ORDERS_SELECTOR).click();
    }

    public void openReservationSection() {
        helper.widget(RESERVATIONS_SELECTOR).click();
    }


}