package com.atul.automation.builders;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class RequestBuilder {

    public static RequestSpecification getRequest() {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .accept("application/json");
    }

    public static RequestSpecification getPostRequest(Map<String, Object> body) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .accept("application/json")
                .body(body);
    }

    public static RequestSpecification getAuthenticatedRequest(String token, Map<String, Object> body) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .accept("application/json")
                .header("Cookie", "token=" + token)
                .body(body);
    }

    public static RequestSpecification getAuthenticatedDeleteRequest(String token) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .header("Cookie", "token=" + token);
    }
}
