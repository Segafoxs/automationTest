package api;

import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class UserApi {

    public ValidatableResponse getUserForId(int id) {
        return
            given()
            .when()
                .get("/users/%d".formatted(id))
            .then()
                .statusCode(200);
    }
}
