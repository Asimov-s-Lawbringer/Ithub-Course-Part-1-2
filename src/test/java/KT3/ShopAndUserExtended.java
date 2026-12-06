package KT3;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasKey;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class) //чтобы было по порядку
    public class ShopAndUserExtended extends Basic {

        private static final String USERNAME = "Bes";
        private static final int ORDER_ID = 1871;

        @Test
        @Order(1)
        @DisplayName("Инннициализация пользователя")
        void createUserTest() {
            String userJson = """
                    {
                      "id": 1871,
                      "username": "%s",
                      "firstName": "Bes",
                      "lastName": "Bes",
                      "email": "java@love.ru",
                      "password": "12345",
                      "phone": "88005553535",
                      "userStatus": 1
                    }
                    """.formatted(USERNAME);

            given()
                    .contentType(ContentType.JSON)
                    .body(userJson)
                    .when()
                    .post("/user")
                    .then()
                    .statusCode(200)
                    .body("message", equalTo("1871"));
        }

        @Test
        @Order(2)
        @DisplayName("Поиски пользователя по нику")
        void getUserTest() {
            when()
                    .get("/user/" + USERNAME)
                    .then()
                    .statusCode(200)
                    .body("firstName", equalTo("Bes"))
                    .body("email", equalTo("java@love.ru"));
        }

        @Test
        @Order(3)
        @DisplayName("Обновление данных пользователя")
        void updateUserTest() {
            String updatedJson = """
                    {
                      "id": 1871,
                      "username": "%s",
                      "firstName": "Bes2",
                      "lastName": "Bes2",
                      "email": "lead@love.ru",
                      "password": "qwerty",
                      "phone": "88005553535",
                      "userStatus": 1
                    }
                    """.formatted(USERNAME);

            given()
                    .contentType(ContentType.JSON)
                    .body(updatedJson)
                    .when()
                    .put("/user/" + USERNAME)
                    .then()
                    .statusCode(200);
        }

        @Test
        @Order(4)
        @DisplayName("Удаление пользователя")
        void deleteUserTest() {
            when()
                    .delete("/user/" + USERNAME)
                    .then()
                    .statusCode(200)
                    .body("message", equalTo(USERNAME));
        }

        @Test
        @Order(5)
        @DisplayName("Создание заказа в магазине")
        void createOrderTest() {
            String orderJson = """
            {
              "id": %d,
              "petId": 100500,
              "quantity": 1,
              "shipDate": "2026-12-02T10:00:00.000Z",
              "status": "placed",
              "complete": true
            }
            """.formatted(ORDER_ID);

            given()
                    .contentType(ContentType.JSON)
                    .body(orderJson)
                    .when()
                    .post("/store/order")
                    .then()
                    .statusCode(200)
                    .body("id", equalTo(ORDER_ID))
                    .body("status", equalTo("placed"));
        }

        @Test
        @Order(6)
        @DisplayName("Получение заказа по id")
        void getOrderByIdTest() {
            when()
                    .get("/store/order/" + ORDER_ID)
                    .then()
                    .statusCode(200)
                    .body("id", equalTo(ORDER_ID))
                    .body("petId", equalTo(100500));
        }

        @Test
        @Order(7)
        @DisplayName("Проверка склада")
        void getInventoryTest() {
            when()
                    .get("/store/inventory")
                    .then()
                    .statusCode(200)
                    .body("$", hasKey("available"));
        }

        @Test
        @Order(8)
        @DisplayName("Удаление заказа по id")
        void deleteOrderTest() {
            when()
                    .delete("/store/order/" + ORDER_ID)
                    .then()
                    .statusCode(200)
                    .body("message", equalTo(String.valueOf(ORDER_ID)));
        }
    }

