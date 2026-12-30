package com.diego.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class UsersApiTest {

    private final String BASE = "https://reqres.in/api";

    @Test
    public void getUserDevuelve200YDatosCorrectos() {
        given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get(BASE + "/users/2")
                .then()
                .statusCode(200)
                .body("data.id", equalTo(2))
                .body("data.email", containsString("@reqres.in"));
    }

    @Test
    public void getUserInexistenteDevuelve404() {
        given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get(BASE + "/users/999")
                .then()
                .statusCode(404);
    }

    @Test
    public void crearUsuarioDevuelve201() {
        String body = "{\"name\": \"Diego\", \"job\": \"QA Engineer\"}";

        given()
                .header("x-api-key", "reqres-free-v1")
                .contentType("application/json")
                .body(body)
                .when()
                .post(BASE + "/users")
                .then()
                .statusCode(201)
                .body("name", equalTo("Diego"))
                .body("id", notNullValue());
    }
    @Test
    public void actualizarTrabajoDelUsuarioDevuelve200() {
        String body = "{\"job\": \"QA Lead\"}";

        given()
                .header("x-api-key", "reqres-free-v1")
                .contentType("application/json")
                .body(body)
                .when()
                .patch(BASE + "/users/2")
                .then()
                .statusCode(200)
                .body("job", equalTo("QA Lead"))
                .body("updatedAt", notNullValue());
    }
    @Test
    public void borrarUsuarioDevuelve204() {
        given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .delete(BASE + "/users/2")
                .then()
                .statusCode(204)
                .body(emptyOrNullString());
    }
}