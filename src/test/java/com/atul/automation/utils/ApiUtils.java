package com.atul.automation.utils;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiUtils {

    public static Response get(RequestSpecification request, String endpoint) {
        return request.get(endpoint);
    }

    public static Response post(RequestSpecification request, String endpoint) {
        return request.post(endpoint);
    }

    public static Response put(RequestSpecification request, String endpoint) {
        return request.put(endpoint);
    }

    public static Response patch(RequestSpecification request, String endpoint) {
        return request.patch(endpoint);
    }

    public static Response delete(RequestSpecification request, String endpoint) {
        return request.delete(endpoint);
    }
}
