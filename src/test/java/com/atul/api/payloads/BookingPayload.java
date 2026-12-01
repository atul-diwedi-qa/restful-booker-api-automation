package com.atul.api.payloads;

import java.util.LinkedHashMap;
import java.util.Map;

public class BookingPayload {

    public static Map<String, Object> validBooking() {
        Map<String, Object> dates = new LinkedHashMap<>();
        dates.put("checkin", "2026-12-10");
        dates.put("checkout", "2026-12-15");

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("firstname", "Test");
        body.put("lastname", "User");
        body.put("totalprice", 1500);
        body.put("depositpaid", true);
        body.put("bookingdates", dates);
        body.put("additionalneeds", "Breakfast");
        return body;
    }

    private BookingPayload() {
    }
}
