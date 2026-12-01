package com.atul.api.tests;

import com.atul.api.base.BaseTest;
import com.atul.api.endpoints.Endpoints;
import com.atul.api.payloads.BookingPayload;
import com.atul.api.validators.ResponseValidator;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class BookingTests extends BaseTest {

    @Test
    public void getAllBookingIds_returns200() {
        Response response = given()
                .when()
                .get(Endpoints.BOOKING);

        ResponseValidator.validateStatusCode(response, 200);
        Assert.assertTrue(response.jsonPath().getList("bookingid").size() > 0,
                "Expected at least one booking id");
    }

    @Test
    public void createBooking_returnsBookingIdAndSavedDetails() {
        Response response = given()
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .body(BookingPayload.validBooking())
                .when()
                .post(Endpoints.BOOKING);

        ResponseValidator.validateStatusCode(response, 200);
        Assert.assertNotNull(response.jsonPath().get("bookingid"), "bookingid should be present");
        ResponseValidator.validateFieldEquals(response, "booking.firstname", "Test");
        ResponseValidator.validateFieldEquals(response, "booking.totalprice", 1500);
        ResponseValidator.validateFieldEquals(response, "booking.bookingdates.checkin", "2026-12-10");
    }
}
