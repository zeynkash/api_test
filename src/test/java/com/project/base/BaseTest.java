package com.project.base;

import io.restassured.RestAssured;
import org.junit.BeforeClass;

public class BaseTest {

    @BeforeClass
    public static void setup() {
        // Defining the base URI for the project
        RestAssured.baseURI = "https://reqres.in/api";
    }
}