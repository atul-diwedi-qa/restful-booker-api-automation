package com.atul.api.base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    protected static final String BASE_URL = "https://restful-booker.herokuapp.com";

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }
}
