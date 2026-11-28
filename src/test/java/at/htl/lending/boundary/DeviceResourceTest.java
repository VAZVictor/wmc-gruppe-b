package at.htl.lending.boundary;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class DeviceResourceTest {

    // vorgegeben: Hilfs-Methode zum Anlegen eines Devices (condition 2)
    static long createDevice(String name, String type) {
        return given()
                .contentType(ContentType.JSON)
                .body(Map.of("name", name, "type", type, "condition", 2))
                .when().post("/devices")
                .then().statusCode(201)
                .extract().jsonPath().getLong("id");
    }

    @Test
    void createReturns201WithLocation() {
        // TODO (Aufgabe 5): POST /devices mit name "Canon EOS 250D", type "camera",
        // condition 1, lentTo "Eve" -> statusCode(201),
        // header("Location", containsString("/devices/")),
        // body("id", notNullValue()), body("lentTo", nullValue())
        given()
                .contentType(ContentType.JSON)
                .body(Map.of("name", "Canon EOS 250D", "type", "camera", "condition", 1, "lentTo", "Eve"))
                .when().post("/devices")
                .then()
                .statusCode(201)
                .header("Location", containsString("/devices/"))
                .body("id", notNullValue())
                .body("lentTo", nullValue());
    }

    @Test
    void lendTwiceReturns409() {
        // TODO (Aufgabe 5): long id = createDevice("ThinkPad T14", "laptop");
        // 1. Lend pupil "Max" -> 200, body("lentTo", equalTo("Max"))
        // 2. Lend pupil "Eva" -> 409, body("message", containsString("already lent"))
        long id = createDevice("ThinkPad T14", "laptop");

        given()
                .contentType(ContentType.JSON)
                .body(Map.of("pupil", "Max"))
                .when().post("/devices/" + id + "/lend")
                .then()
                .statusCode(200)
                .body("lentTo", equalTo("Max"));

        given()
                .contentType(ContentType.JSON)
                .body(Map.of("pupil", "Eva"))
                .when().post("/devices/" + id + "/lend")
                .then()
                .statusCode(409)
                .body("message", containsString("already lent"));
    }

    @Test
    void unknownDeviceReturns404WithMessage() {
        // TODO (Aufgabe 5): GET /devices/99999 -> 404, body("message", containsString("99999"))
        given()
                .when().get("/devices/99999")
                .then()
                .statusCode(404)
                .body("message", containsString("99999"));
    }
}