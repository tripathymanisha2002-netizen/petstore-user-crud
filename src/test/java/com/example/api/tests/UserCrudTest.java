package com.example.api.tests;

import com.example.api.base.BaseTest;
import com.example.api.model.User;
import com.example.api.utils.TestData;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserCrudTest extends BaseTest {

    User user = TestData.createSampleUser();

    @Test(priority = 1)
    public void createUserTest() {
        given()
            .contentType(ContentType.JSON)
            .body(user)
        .when()
            .post("/user")
        .then()
            .statusCode(200)
            .body("code", equalTo(200));
    }

    @Test(priority = 2)
    public void getUserTest() {
        given()
            .pathParam("username", user.getUsername())
        .when()
            .get("/user/{username}")
        .then()
            .statusCode(200)
            .body("username", equalTo(user.getUsername()))
            .body("email", equalTo(user.getEmail()));
    }

    @Test(priority = 3)
    public void updateUserTest() {
        user.setFirstName("UpdatedName");

        given()
            .contentType(ContentType.JSON)
            .pathParam("username", user.getUsername())
            .body(user)
        .when()
            .put("/user/{username}")
        .then()
            .statusCode(200)
            .body("code", equalTo(200));
    }

    @Test(priority = 4)
    public void deleteUserTest() {
        given()
            .pathParam("username", user.getUsername())
        .when()
            .delete("/user/{username}")
        .then()
            .statusCode(200)
            .body("code", equalTo(200));
    }
}
