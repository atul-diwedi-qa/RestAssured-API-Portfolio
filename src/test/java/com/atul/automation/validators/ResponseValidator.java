package com.atul.automation.validators;

import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseValidator {

    public static void validateStatusCode(Response response, int expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "Status Code validation failed");
    }

    public static void validateFieldNotNull(Response response, String jsonPath) {
        Assert.assertNotNull(response.jsonPath().get(jsonPath), "Expected non-null value for: " + jsonPath);
    }

    public static void validateFieldEquals(Response response, String jsonPath, Object expectedValue) {
        Assert.assertEquals(response.jsonPath().get(jsonPath), expectedValue, "Mismatch for field: " + jsonPath);
    }
}
