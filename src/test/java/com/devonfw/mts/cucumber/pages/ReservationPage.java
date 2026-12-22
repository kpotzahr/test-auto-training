package com.devonfw.mts.cucumber.pages;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.devonfw.mts.cucumber.data.CukesBookingData;
import com.devonfw.mts.shared.DateTimeUtils;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

@Component
public class ReservationPage {
    private static final String TABLE_ROWS_SELECTOR = "tbody tr";
    private static final String FILTER_SELECTOR = "#mat-expansion-panel-header-1";
    private static final String EMAIL_INPUT_SELECTOR = "[name='email']";
    private static final String SUBMIT_SELECTOR = "button[name='reservationApplyFilters']";

    private static final String COLUMN_BOOKING_DATE_SEARCH = ".cdk-column-bookingDate";
    private static final String COLUMN_EMAIL_SEARCH = ".cdk-column-email";
    private static final String COLUMN_BOOKING_TOKEN_SEARCH = ".cdk-column-bookingToken";

    @Autowired
    private WidgetHelper helper;

    @Autowired
    private BrowserAccess browserAccess;

    public List<CukesBookingData> getReservations(String email) {
        filterByEmail(email);
        return getReservationsFromTable();
    }

    private void filterByEmail(String email) {
        helper.widget(FILTER_SELECTOR).click();
        browserAccess.page().locator(EMAIL_INPUT_SELECTOR).nth(1).fill(email);
        helper.widget(SUBMIT_SELECTOR).click();
    }

    private List<CukesBookingData> getReservationsFromTable() {
        List<CukesBookingData> reservations = new ArrayList<>();
        Page page = browserAccess.page();
        List<Locator> reservationLines = page.locator(TABLE_ROWS_SELECTOR).all();

        for (Locator reservationLine : reservationLines) {
            Instant date = DateTimeUtils.parseUiDateTime(
                    getCellText(reservationLine, COLUMN_BOOKING_DATE_SEARCH));
            String email = getCellText(reservationLine, COLUMN_EMAIL_SEARCH);
            String id = getCellText(reservationLine, COLUMN_BOOKING_TOKEN_SEARCH);
            reservations.add(new CukesBookingData(date, email, id));
        }
        return reservations;
    }

    private String getCellText(Locator row, String columnSelector) {
        String text = row.locator(columnSelector).textContent();
        return null == text ? "" : text.trim();
    }

}