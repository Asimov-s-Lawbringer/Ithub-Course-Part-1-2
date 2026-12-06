package KT6_Test_Source;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DogApiClient {

    public DogApiClient() {
        RestAssured.baseURI = "https://dog.ceo";
    }

    public Response getAllBreeds() {
        return RestAssured.get("/breeds/list/all");
    }

    public Response getRandomImages(int count) {
        if (count <= 0) {
            return RestAssured.get("/breeds/image/random");
        }
        return RestAssured.get("/breeds/image/random/" + count);
    }
}

