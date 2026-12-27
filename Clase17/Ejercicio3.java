import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Ejercicio3 {

    private static final HttpClient httpClient = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_1_1)
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public static void main(String[] args) throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create("https://httpbin.org/get"))
                .setHeader("User-Agent", "Java 11 HttpClient Bot")
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        HttpHeaders headers = response.headers();

        // Exercise 1: print headers using an Iterator
        System.out.println("=== Headers originales (Iterator) ===");
        Iterator<Map.Entry<String, List<String>>> it = headers.map().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, List<String>> entrada = it.next();
            System.out.println(entrada.getKey() + ":" + entrada.getValue());
        }

        // Exercise 2: mutable copy plus Set-Cookie headers
        Map<String, List<String>> nuevoMapa = new HashMap<>();
        headers.map().forEach((k, v) -> nuevoMapa.put(k, new ArrayList<>(v)));

        List<String> cookies = nuevoMapa.computeIfAbsent("Set-Cookie", k -> new ArrayList<>());
        cookies.add("Max-Age=0");
        cookies.add("id=123");
        cookies.add("theme=dark");

        System.out.println("=== Nuevo mapa (forEach) ===");
        nuevoMapa.forEach((k, v) -> System.out.println(k + ":" + v));

        // Exercise 3: entrySet -> stream -> sorted by key -> forEach
        System.out.println("=== Nuevo mapa ordenado por llave (stream + sorted) ===");
        nuevoMapa.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey(String.CASE_INSENSITIVE_ORDER))
                .forEach(e -> System.out.println(e.getKey() + ":" + e.getValue()));

        System.out.println(response.statusCode());
        System.out.println(response.body());
    }
}