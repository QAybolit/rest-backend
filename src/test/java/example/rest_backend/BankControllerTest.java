package example.rest_backend;

import example.rest_backend.domain.UserInfo;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.with;

public class BankControllerTest {

    private RequestSpecification requestSpec = with()
            .baseUri("http://localhost:8080")
            .contentType(ContentType.JSON)
            .accept(ContentType.JSON)
            .log().all();

    @Test
    public void bankControllerTest() {
        UserInfo[] userInfos = given(requestSpec)
                .when()
                .get("/user/getAll")
                .then()
                .statusCode(200)
                .log().all()
                .extract().as(UserInfo[].class);
    }
}
