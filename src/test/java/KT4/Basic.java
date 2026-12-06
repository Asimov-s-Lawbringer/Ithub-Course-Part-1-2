package KT4;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public class Basic {
    @BeforeAll
    public static void execute() {
        RestAssured.baseURI = "https://dog.ceo/api";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails(); //чтото на латыни
    }
}
