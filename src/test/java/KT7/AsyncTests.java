package KT7;

import org.junit.jupiter.api.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.*;
import java.util.concurrent.*;
import static org.junit.jupiter.api.Assertions.*;

public class AsyncTests {
    @Test
    @Order(1)
    @DisplayName("Успешный Промис")
    void testFutureResolvesWithValue() throws Exception {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Успешный успех из Промиса";
        });

        String result = future.get(2, TimeUnit.SECONDS);
        assertEquals("Успешный успех из Промиса", result);
    }
    @Test
    @Order(2)
    @DisplayName("Отклонение промиса с исключением")
    void testFutureRejectsWithException() {
        CompletableFuture<String> failedFuture = CompletableFuture.supplyAsync(() -> {
            throw new IllegalArgumentException("Некорректные данные");
        });

        ExecutionException exception = assertThrows(ExecutionException.class, () -> {
            failedFuture.get(2, TimeUnit.SECONDS);
        });

        assertInstanceOf(IllegalArgumentException.class, exception.getCause());
        assertEquals("Некорректные данные", exception.getCause().getMessage());
    }

    @Test
    @Order(3)
    @DisplayName("Асинхронный запрос к внешнему апи")
    void testAsyncHttpRequest() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://dog.ceo/api/breeds/list/all"))
                .header("User-Agent", "Mozilla/5.0")
                .GET()
                .build();

        CompletableFuture<HttpResponse<String>> responseFuture =
                client.sendAsync(request, HttpResponse.BodyHandlers.ofString());

        HttpResponse<String> response = responseFuture.get(5, TimeUnit.SECONDS);

        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("\"status\":\"success\""));
    }

    @Test
    @Order(4)
    @DisplayName("Асинхронное добавление записи в локальную бдшку")
    void testAsyncDatabaseInsert() throws Exception {

        String jdbcUrl = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";

        CompletableFuture<Integer> dbFuture = CompletableFuture.supplyAsync(() -> {
            try (Connection conn = DriverManager.getConnection(jdbcUrl, "user123", "123");
                 Statement stmt = conn.createStatement()) {

                stmt.execute("CREATE TABLE IF NOT EXISTS dogs (id INT PRIMARY KEY, breed VARCHAR(50))");
                int rowsInserted = stmt.executeUpdate("INSERT INTO dogs VALUES (1, 'Hound')");

                ResultSet rs = stmt.executeQuery("SELECT breed FROM dogs WHERE id = 1");
                assertTrue(rs.next());
                assertEquals("Hound", rs.getString("breed"));

                return rowsInserted;
            } catch (SQLException e) {
                throw new CompletionException(e);
            }
        });

        assertEquals(1, dbFuture.get(3, TimeUnit.SECONDS));
    }

    @Test
    @Order(5)
    @DisplayName("Запуск асинхронной задачи в отдельном потоке")
    void testAsyncFunctionInSeparateThread() throws Exception {
        ExecutorService customExecutor = Executors.newSingleThreadExecutor();
        String mainThreadName = Thread.currentThread().getName();

        try {
            CompletableFuture<String> threadFuture = CompletableFuture.supplyAsync(() -> {
                String workerThreadName = Thread.currentThread().getName();
                assertNotEquals(mainThreadName, workerThreadName);
                return "Выполнено в потоке" + workerThreadName;
            }, customExecutor);

            String result = threadFuture.get(2, TimeUnit.SECONDS);
            assertTrue(result.startsWith("Выполнено в потоке"));
        } finally {
            customExecutor.shutdown();
        }
    }
}

