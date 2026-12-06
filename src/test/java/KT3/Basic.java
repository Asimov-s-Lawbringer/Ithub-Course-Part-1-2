package KT3;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public class Basic {
    @BeforeAll
    public static void execute() {
        RestAssured.baseURI = "https://swagger.io";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails(); //чтото на латыни
    }
}
