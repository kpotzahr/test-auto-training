package com.devonfw.mts.cucumber.pages;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class ConfirmationPage {
    private static final String BOOKING_DATE_TIME_SELECTOR = "[data-testid='date-value']";
    private static final String NAME_SELECTOR = "[data-testid='name-value']";
    private static final String EMAIL_SELECTOR = "[data-testid='email-value']";
    private static final String GUESTS_SELECTOR = "[data-testid='guests-value']";
    private static final String CONFIRM_SELECTOR = "[data-testid='booking-send-button']";

    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("MM/dd/yyyy, h:mm a")
                    .withLocale(Locale.getDefault())
                    .withZone(ZoneId.systemDefault());

    @Autowired
    private WidgetHelper helper;

    public void waitUntilActive() {
        helper.widget(CONFIRM_SELECTOR).locator().waitFor();
    }

    public String getEmail() {
        return helper.widget(EMAIL_SELECTOR).getText();
    }

    public String getName() {
        return helper.widget(NAME_SELECTOR).getText();
    }

    public int getNumberOfGuests() {
        return Integer.parseInt(helper.widget(GUESTS_SELECTOR).getText());
    }

    public Instant getBookingDateTime() {
        return DATE_TIME_FORMATTER.parse(helper.widget(BOOKING_DATE_TIME_SELECTOR).getText(), Instant::from);
    }
}