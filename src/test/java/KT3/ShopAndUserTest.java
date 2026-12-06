package KT3;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;

public class ShopAndUserTest extends Basic {
    //пример одного теста дкт под джунитом
    @Test //ДКТ как на документации
    public void getInventoryTest() {
        when()
                .get("/store/inventory")
                .then()
                .statusCode(200);

    }
}

