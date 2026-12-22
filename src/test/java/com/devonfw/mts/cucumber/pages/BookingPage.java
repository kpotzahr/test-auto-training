package com.devonfw.mts.cucumber.pages;


import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.devonfw.mts.shared.DateTimeUtils;

@Component
public class BookingPage {
    private static final String DATE_SELECTOR = "[data-testid='booking-date-input']";
    private static final String NAME_SELECTOR = "[data-testid='booking-name-input']";
    private static final String EMAIL_SELECTOR = "[data-testid='booking-email-input']";
    private static final String GUESTS_SELECTOR = "[data-testid='booking-guests-input']";
    private static final String ACCEPT_SELECTOR = "[data-testid='booking-accept-terms-checkbox']";
    private static final String BOOK_TABLE_SELECTOR = "[data-testid='booking-submit-button']";
    private static final String CONFIRM_SELECTOR = "[data-testid='booking-send-button']";

    private static final String TABLE_SUCCESFULLY_BOOKED = "Table succesfully booked";


    @Autowired
    private WidgetHelper helper;

    public void acceptTerms(boolean accept) {
        helper.checkbox(ACCEPT_SELECTOR).select(accept);
    }

    public boolean isBookingPossible() {
        return helper.button(BOOK_TABLE_SELECTOR).isEnabled();
    }

    public void enterTimeAndDate(String dateTime) {
        helper.inputfield(DATE_SELECTOR).enter(dateTime);
    }

    public void enterTimeAndDate(Instant dateTime) {
        LocalDateTime localDateTime = LocalDateTime.ofInstant(dateTime, ZoneId.systemDefault());
        enterTimeAndDate(DateTimeFormatter.ofPattern(DateTimeUtils.DATE_TIME_FORMAT_UI)
                .format(localDateTime));
    }

    public void enterEmail(String email) {
        helper.inputfield(EMAIL_SELECTOR).enter(email);
    }

    public void enterName(String name) {
        helper.inputfield(NAME_SELECTOR).enter(name);
    }

    public void enterGuests(String numberOfGuests) {
        helper.inputfield(GUESTS_SELECTOR).enter(numberOfGuests);
    }

    public void enterGuests(int numberOfGuests) {
        enterGuests(String.valueOf(numberOfGuests));
    }

    public void bookTableAndConfirm() {
        bookTable();
        helper.button(CONFIRM_SELECTOR).click();
    }

    public void bookTable() {
        helper.button(BOOK_TABLE_SELECTOR).click();
    }

    public boolean isSuccessMessageShown() {
        return helper.snackbar().containsMessage(TABLE_SUCCESFULLY_BOOKED);
    }
}