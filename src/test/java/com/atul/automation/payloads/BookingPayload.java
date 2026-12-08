package com.atul.automation.payloads;

import java.util.HashMap;
import java.util.Map;

public class BookingPayload {

    public static Map<String, Object> authPayload(String username, String password) {
        Map<String, Object> body = new HashMap<>();
        body.put("username", username);
        body.put("password", password);
        return body;
    }

    public static Map<String, Object> createBookingPayload(String firstName, String lastName, int totalPrice,
                                                           boolean depositPaid, String checkin, String checkout,
                                                           String additionalNeeds) {
        Map<String, String> bookingDates = new HashMap<>();
        bookingDates.put("checkin", checkin);
        bookingDates.put("checkout", checkout);

        Map<String, Object> body = new HashMap<>();
        body.put("firstname", firstName);
        body.put("lastname", lastName);
        body.put("totalprice", totalPrice);
        body.put("depositpaid", depositPaid);
        body.put("bookingdates", bookingDates);
        body.put("additionalneeds", additionalNeeds);
        return body;
    }

    public static Map<String, Object> partialUpdatePayload(String firstName, String lastName) {
        Map<String, Object> body = new HashMap<>();
        body.put("firstname", firstName);
        body.put("lastname", lastName);
        return body;
    }
}
