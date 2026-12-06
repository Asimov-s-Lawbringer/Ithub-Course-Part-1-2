package KT4;

import org.junit.jupiter.api.*;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasKey;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DogAPITests {
    private static final String BREED = "hound";
    private static final String SUB_BREED = "afghan";

    @Test
    @Order(1)
    @DisplayName("Породы и получение списка всех пород")
    void getAllBreedsTest() {
        when()
                .get("/breeds/list/all")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", hasKey(BREED));
    }

    @Test
    @Order(2)
    @DisplayName("Породы и проверка подпород внутри хаунда")
    void getBreedSubBreedsFromAllTest() {
        when()
                .get("/breeds/list/all")
                .then()
                .statusCode(200)
                .body("message." + BREED, hasItem(SUB_BREED));
    }

    @Test
    @Order(3)
    @DisplayName("Породы и получение всех фоток конкретной породы")
    void getBreedImagesTest() {
        when()
                .get("/breed/" + BREED + "/images")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", not(empty()));
    }

    @Test
    @Order(4)
    @DisplayName("Породы и получение одной фотки породы")
    void getRandomBreedImageTest() {
        when()
                .get("/breed/" + BREED + "/images/random")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", containsString("/" + BREED));
    }

    @Test
    @Order(5)
    @DisplayName("Породы и запрос несуществующей породы, будет 404 по идее")
    void getNonExistentBreedTest() {
        when()
                .get("/breed/catsphinx_XD/images")
                .then()
                .statusCode(404)
                .body("status", equalTo("error"));
    }

    @Test
    @Order(6)
    @DisplayName("Подпороды и получение списка подпород для породы")
    void getSubBreedsListTest() {
        when()
                .get("/breed/" + BREED + "/list")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", hasItems("afghan", "basset", "blood"));
    }

    @Test
    @Order(7)
    @DisplayName("Подпороды и пустой список подпород для породы без них")
    void getEmptySubBreedsListTest() {
        when()
                .get("/breed/pug/list")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", empty());
    }

    @Test
    @Order(8)
    @DisplayName("Подпороды и получение всех фото подпороды")
    void getSubBreedImagesTest() {
        when()
                .get("/breed/" + BREED + "/" + SUB_BREED + "/images")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", not(empty()));
    }

    @Test
    @Order(9)
    @DisplayName("Подпороды и получение одной фотки подпороды случайно")
    void getRandomSubBreedImageTest() {
        when()
                .get("/breed/" + BREED + "/" + SUB_BREED + "/images/random")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", containsString(BREED + "-" + SUB_BREED));
    }

    @Test
    @Order(10)
    @DisplayName("Подпороды и запрос несуществующей подпороды, ждем 404")
    void getNonExistentSubBreedTest() {
        when()
                .get("/breed/" + BREED + "/definatelyNOTcat/images")
                .then()
                .statusCode(404)
                .body("status", equalTo("error"));
    }

    @Test
    @Order(11)
    @DisplayName("Изображения и одна случайная фотка из всей базы")
    void getRandomImageTest() {
        when()
                .get("/breeds/image/random")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", startsWith("https://dog.ceo"));
    }

    @Test
    @Order(12)
    @DisplayName("Изображения и массив из нескольких случайных фото,ну тут три например")
    void getMultipleRandomImagesTest() {
        int count = 3;
        when()
                .get("/breeds/image/random/" + count)
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", hasSize(count));
    }

    @Test
    @Order(13)
    @DisplayName("Изображения и массив из четырех случайных фото конкретной породы")
    void getMultipleRandomBreedImagesTest() {
        int count = 4;
        when()
                .get("/breed/" + BREED + "/images/random/" + count)
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", hasSize(count));
    }

    @Test
    @Order(14)
    @DisplayName("Изображения и проверка лимита выдачи, максимум 50 картинок")
    void getMaxLimitRandomImagesTest1() {
        when()
                .get("/breeds/image/random/100")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", hasSize(50));
    }

    @Test
    @Order(15)
    @DisplayName("Изображения и передача текста вместо количества картинок, ждем 404")
    void getInvalidCountRandomImagesTest() {
        when()
                .get("/breeds/image/random/ne_number")
                .then()
                .statusCode(404)
                .body("status", equalTo("error"));
    }
}
