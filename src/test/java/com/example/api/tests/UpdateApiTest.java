package com.example.api.tests;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.notNullValue;

public class UpdateApiTest extends BaseApiTest {
    @Test
    public void getUserByIdReturnsExpectedUser() {
        given()
                .spec(requestSpecification)
        .when()
                .get("/api/users/2")
        .then()
                .statusCode(200)
                .body("data.id", equalTo(2))
                .body("data.first_name", equalTo("Janet"));
    }

    @Test
    public void listUsersReturnsRequestedPage() {
        Response response = given()
                .spec(requestSpecification)
        .when()
                .get("/api/users?page=2")
        .then()
                .statusCode(200)
                .extract()
                .response();

        assertThat(response.path("page"), equalTo(2));
        assertThat(response.path("data"), not(empty()));
    }

    @Test
    public void createUserReturnsCreatedUser() {
        Map<String, String> newUser = Map.of("name", "morpheus", "job", "leader");

        given()
                .spec(requestSpecification)
                .body(newUser)
        .when()
                .post("/api/users")
        .then()
                .statusCode(201)
                .body("name", equalTo(newUser.get("name")))
                .body("job", equalTo(newUser.get("job")))
                .body("id", notNullValue());
    }
    @Test
    public void updateuser () {
        Map<String, String> newUser = Map.of("name", "morpheus", "job", "leader");

        given()
                .spec(requestSpecification)
                .body(newUser)
        .when()
                .put("/api/users/2")
        .then()
                .statusCode(201)
                .body("name", equalTo(newUser.get("name")))
                .body("job", equalTo(newUser.get("job")))
                .body("id", notNullValue());

    }
    @Test
     public void patchuser () {
        Map<String, String> newUser = Map.of( "job", "Milkman");

        given()
                .spec(requestSpecification)
                .body(newUser)
        .when()
                .patch("/api/users/2")
        .then()
                .statusCode(200)
              .body("job", equalTo(newUser.get("job")))
                .body("id", notNullValue());
     }
}


