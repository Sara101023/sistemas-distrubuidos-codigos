import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Ejercicio1 {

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

        // HttpHeaders: immutable view of the response headers
        HttpHeaders headers = response.headers();

        // Iterate the Map<String, List<String>> explicitly with an Iterator
        Map<String, List<String>> mapa = headers.map();
        Iterator<Map.Entry<String, List<String>>> it = mapa.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, List<String>> entrada = it.next();
            String clave = entrada.getKey();
            List<String> valores = entrada.getValue();
            System.out.println(clave + ":" + valores);
        }

        // print status code
        System.out.println(response.statusCode());

        // print response body
        System.out.println(response.body());
    }
}