package com.project.tests;

import com.project.base.BaseTest;
import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.junit.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ReqresApiTest extends BaseTest {

    // Requirement: GET Request
    @Test
    public void getSingleUserTest() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .get("/users/2")
                .then()
                // Requirement: Status Code Control
                .statusCode(200)
                // Requirement: Response Body Control
                .body("data.first_name", equalTo("Janet"))
                .body("data.last_name", equalTo("Weaver"))
                // Requirement: Response time check (under 2000ms)
                .time(lessThan(2000L));
    }

    // Requirement: POST Request with Body
    @Test
    public void createUserTest() {
        // Preparing JSON Request Body [cite: 10]
        JSONObject requestParams = new JSONObject();
        requestParams.put("name", "Morpheus");
        requestParams.put("job", "Leader");

        given()
                .contentType(ContentType.JSON)
                .body(requestParams.toString()) // Requirement: Request Body
                .when()
                .post("/users")
                .then()
                // Requirement: Status Code Control (201 Created)
                .statusCode(201)
                // Requirement: Response Body Control
                .body("name", equalTo("Morpheus"))
                .body("job", equalTo("Leader"))
                .body("id", notNullValue()) // Ensure ID is generated
                // Requirement: Response time check
                .time(lessThan(2000L));
    }
}