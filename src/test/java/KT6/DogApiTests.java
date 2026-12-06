package KT6;


import KT6_Test_Source.DogApiClient;
import org.junit.jupiter.api.Test;
import static org.hamcrest.Matchers.*;

public class DogApiTests {

    private DogApiClient client = new DogApiClient();

    @Test
    void testAllBreeds() {
        client.getAllBreeds()
                .then()
                .statusCode(200)
                .body("status", equalTo("success"));
    }

    @Test
    void testRandomImages() {
        client.getRandomImages(3)
                .then()
                .statusCode(200)
                .body("message", hasSize(3));
    }
}
