package KT8;

import KT8_Test_Source.AsyncJsonClient;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.net.http.HttpClient;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertTrue;

class AsyncFuncWithAllureReport {

    private AsyncJsonClient jsonClient = new AsyncJsonClient(HttpClient.newHttpClient());

    @Test
    @Tag("api")
    @Severity(SeverityLevel.NORMAL) //важность может быть еще блокер как мы проходили или наоброт тривиал (типо иконка на страинце не грузит)
    @DisplayName("Асинхронный запрос списка пород из догапи")
    @Description("Проверяет получение json со статусом успех по url")
    void testAsyncHttpRequest() throws Exception {
        String body = fetchJsonStep("https://dog.ceo/api/breeds/list/all");
        verifySuccess(body);
    }

    @Step("Запросить json по url")
    String fetchJsonStep(String url) throws Exception {
        String body = jsonClient.fetchJson(url).get(5, TimeUnit.SECONDS);
        Allure.addAttachment("response.json", "application/json", body, ".json"); //void
        return body;
    }

    @Step("Проверка статуса успех в ответе")
    void verifySuccess(String body) {
        assertTrue(body.contains("\"status\":\"success\""));
        assertTrue(body.contains("\"message\""));
    }
}
