package KT8_Test_Source;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class AsyncJsonClient {
    private HttpClient client;

    public AsyncJsonClient(HttpClient client) {
        this.client = client;
    }

    public CompletableFuture<String> fetchJson(String url) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "Mozilla/5.0")
                .GET()
                .build();

        return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(response -> {
                    if (response.statusCode() != 200) {
                        throw new IllegalStateException("ошибка:" + response.statusCode());
                    }
                    return response.body();
                });
    }
}
