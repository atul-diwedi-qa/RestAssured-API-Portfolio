package com.atul.automation.tests;

import com.atul.automation.base.BaseTest;
import com.atul.automation.builders.RequestBuilder;
import com.atul.automation.config.ConfigManager;
import com.atul.automation.endpoints.Endpoints;
import com.atul.automation.payloads.BookingPayload;
import com.atul.automation.utils.ApiUtils;
import com.atul.automation.validators.ResponseValidator;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Map;

public class BookingEndToEndTest extends BaseTest {

    private String authToken;
    private int bookingId;

    @Test(priority = 1, description = "Verify API health check endpoint")
    public void verifyHealthCheck() {
        Response response = ApiUtils.get(RequestBuilder.getRequest(), Endpoints.PING);
        ResponseValidator.validateStatusCode(response, 201);
    }

    @Test(priority = 2, description = "Generate authentication token dynamically")
    public void generateAuthToken() {
        Map<String, Object> body = BookingPayload.authPayload(ConfigManager.USERNAME, ConfigManager.PASSWORD);
        Response response = ApiUtils.post(RequestBuilder.getPostRequest(body), Endpoints.AUTH);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateFieldNotNull(response, "token");
        authToken = response.jsonPath().getString("token");
    }

    @Test(priority = 3, description = "Verify authentication fails with invalid credentials")
    public void invalidAuthTest() {
        Map<String, Object> body = BookingPayload.authPayload(ConfigManager.USERNAME, "wrongpass");
        Response response = ApiUtils.post(RequestBuilder.getPostRequest(body), Endpoints.AUTH);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateFieldEquals(response, "reason", "Bad credentials");
    }

    @Test(priority = 4, description = "Create a new booking and capture booking ID")
    public void createBooking() {
        Map<String, Object> body = BookingPayload.createBookingPayload(
                "Atul", "Diwedi", 2500, true, "2026-12-10", "2026-12-15", "Breakfast"
        );
        Response response = ApiUtils.post(RequestBuilder.getPostRequest(body), Endpoints.BOOKING);

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateFieldNotNull(response, "bookingid");
        ResponseValidator.validateFieldEquals(response, "booking.firstname", "Atul");
        bookingId = response.jsonPath().getInt("bookingid");
    }

    @Test(priority = 5, dependsOnMethods = "createBooking", description = "Retrieve created booking by ID")
    public void getBookingById() {
        Response response = ApiUtils.get(
                RequestBuilder.getRequest().pathParam("id", bookingId),
                Endpoints.BOOKING_BY_ID
        );

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateFieldEquals(response, "firstname", "Atul");
        ResponseValidator.validateFieldEquals(response, "lastname", "Diwedi");
    }

    @Test(priority = 6, dependsOnMethods = {"generateAuthToken", "createBooking"}, description = "Full update of booking via PUT")
    public void updateBooking() {
        Map<String, Object> updatedBody = BookingPayload.createBookingPayload(
                "Atul", "Sharma", 3200, false, "2026-12-11", "2026-12-16", "Airport Pickup"
        );
        Response response = ApiUtils.put(
                RequestBuilder.getAuthenticatedRequest(authToken, updatedBody).pathParam("id", bookingId),
                Endpoints.BOOKING_BY_ID
        );

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateFieldEquals(response, "lastname", "Sharma");
        ResponseValidator.validateFieldEquals(response, "totalprice", 3200);
    }

    @Test(priority = 7, dependsOnMethods = {"generateAuthToken", "createBooking"}, description = "Partial update of booking via PATCH")
    public void partialUpdateBooking() {
        Map<String, Object> patchBody = BookingPayload.partialUpdatePayload("Rahul", "Sharma");
        Response response = ApiUtils.patch(
                RequestBuilder.getAuthenticatedRequest(authToken, patchBody).pathParam("id", bookingId),
                Endpoints.BOOKING_BY_ID
        );

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateFieldEquals(response, "firstname", "Rahul");
    }

    @Test(priority = 8, dependsOnMethods = {"generateAuthToken", "createBooking"}, description = "Delete booking via DELETE and verify removal")
    public void deleteBooking() {
        Response deleteResponse = ApiUtils.delete(
                RequestBuilder.getAuthenticatedDeleteRequest(authToken).pathParam("id", bookingId),
                Endpoints.BOOKING_BY_ID
        );
        ResponseValidator.validateStatusCode(deleteResponse, 201);

        Response getResponse = ApiUtils.get(
                RequestBuilder.getRequest().pathParam("id", bookingId),
                Endpoints.BOOKING_BY_ID
        );
        ResponseValidator.validateStatusCode(getResponse, 404);
    }
}
