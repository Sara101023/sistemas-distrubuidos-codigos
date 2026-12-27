/*
 * Practica - Apache HTTP server benchmarking tool - Ejercicio 2
 * Nombre: Ariadna Sarai Lobato Brito
 * Grupo: 7CM4
 */

import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpContext;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.concurrent.Executors;

public class WebServer {

    private static final String TASK_ENDPOINT = "/task";
    private static final String STATUS_ENDPOINT = "/status";

    private final int port;
    private HttpServer server;

    public static void main(String[] args) {
        int serverPort = 8080;
        if (args.length == 1) {
            serverPort = Integer.parseInt(args[0]);
        }
        WebServer webServer = new WebServer(serverPort);
        webServer.startServer();
        System.out.println("Servidor escuchando en el puerto " + serverPort);
    }

    public WebServer(int port) {
        this.port = port;
    }

    public void startServer() {
        try {
            this.server = HttpServer.create(new InetSocketAddress(port), 0);
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        HttpContext statusContext = server.createContext(STATUS_ENDPOINT);
        HttpContext taskContext = server.createContext(TASK_ENDPOINT);

        statusContext.setHandler(this::handleStatusCheckRequest);
        taskContext.setHandler(this::handleTaskRequest);

        server.setExecutor(Executors.newFixedThreadPool(8));
        server.start();
    }

    // POST /task  cuerpo: "<hashObjetivo>,<primeraLetra>"
    // Recibe una letra inicial y solo dos de busqueda: fija la primera letra e
    // itera las otras dos (de 'aa' a 'zz'), formando contrasenas de 3 letras.
    // Devuelve la contrasena encontrada o "NULL".
    private void handleTaskRequest(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestMethod().equalsIgnoreCase("post")) {
            exchange.close();
            return;
        }

        Headers headers = exchange.getRequestHeaders();
        boolean isDebugMode = headers.containsKey("X-Debug")
                && headers.get("X-Debug").get(0).equalsIgnoreCase("true");

        long startTime = System.nanoTime();

        byte[] requestBytes = exchange.getRequestBody().readAllBytes();
        byte[] responseBytes;
        try {
            responseBytes = buscarContrasena(requestBytes);
        } catch (Exception e) {
            sendResponse(("Error: " + e.getMessage() + "\n").getBytes(), exchange, 400);
            return;
        }

        long finishTime = System.nanoTime();

        // Impresion del servidor: muestra que respondio a la solicitud (NULL u otra)
        System.out.println("Respuesta enviada al cliente: " + new String(responseBytes).trim());

        if (isDebugMode) {
            String debugMessage = formatearTiempo(finishTime - startTime);
            exchange.getResponseHeaders().put("X-Debug-Info", Arrays.asList(debugMessage));
        }

        sendResponse(responseBytes, exchange);
    }

    // Fuerza bruta limitada al bloque de contrasenas que inician con la letra recibida.
    // Solo cambian las dos ultimas letras (26^2 = 676 combinaciones).
    private byte[] buscarContrasena(byte[] requestBytes) throws Exception {
        String[] partes = new String(requestBytes).trim().split(",");
        if (partes.length != 2) {
            throw new IllegalArgumentException("formato esperado: hashObjetivo,primeraLetra");
        }

        String hashObjetivo = partes[0].trim().toLowerCase();
        char primera = partes[1].trim().toLowerCase().charAt(0);
        if (primera < 'a' || primera > 'z') {
            throw new IllegalArgumentException("la primera letra debe estar entre 'a' y 'z'");
        }

        for (char b = 'a'; b <= 'z'; b++) {
            for (char c = 'a'; c <= 'z'; c++) {
                String intento = "" + primera + b + c;
                if (sha256(intento).equals(hashObjetivo)) {
                    return ("La contraseña es: " + intento + "\n").getBytes();
                }
            }
        }

        return "NULL".getBytes();
    }

    private static String sha256(String texto) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(texto.getBytes());
        StringBuilder hex = new StringBuilder();
        for (byte b : hash) {
            hex.append(String.format("%02x", b));
        }
        return hex.toString();
    }

    private void handleStatusCheckRequest(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestMethod().equalsIgnoreCase("get")) {
            exchange.close();
            return;
        }
        sendResponse("El servidor está vivo\n".getBytes(), exchange);
    }

    private static String formatearTiempo(long nanos) {
        long segundos = nanos / 1_000_000_000L;
        long milisegundos = (nanos % 1_000_000_000L) / 1_000_000L;
        return String.format("La operacion tomo %d nanosegundos = %d segundos con %d milisegundos.",
                nanos, segundos, milisegundos);
    }

    private void sendResponse(byte[] responseBytes, HttpExchange exchange) throws IOException {
        sendResponse(responseBytes, exchange, 200);
    }

    private void sendResponse(byte[] responseBytes, HttpExchange exchange, int codigo) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
        exchange.sendResponseHeaders(codigo, responseBytes.length);
        OutputStream outputStream = exchange.getResponseBody();
        outputStream.write(responseBytes);
        outputStream.flush();
        outputStream.close();
        exchange.close();
    }
}
