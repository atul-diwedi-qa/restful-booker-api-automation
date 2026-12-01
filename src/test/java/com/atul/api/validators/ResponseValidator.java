package com.atul.api.validators;

import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseValidator {

    public static void validateStatusCode(Response response, int expected) {
        Assert.assertEquals(response.getStatusCode(), expected,
                "Unexpected status code. Body: " + response.asString());
    }

    public static void validateFieldEquals(Response response, String jsonPath, Object expected) {
        Assert.assertEquals(response.jsonPath().get(jsonPath), expected,
                "Unexpected value at " + jsonPath);
    }

    private ResponseValidator() {
    }
}
