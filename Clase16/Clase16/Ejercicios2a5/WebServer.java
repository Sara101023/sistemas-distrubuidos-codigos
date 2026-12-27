//Ariadna Sarai Lobato Brito-Sistemas distribuidos- 7CM4

// Librerias para construir un servidor HTTP en Java
import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpContext;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.InetSocketAddress;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

public class WebServer {
    // Cadenas correspondientes a los endpoints del servidor
    private static final String TASK_ENDPOINT = "/task";
    private static final String STATUS_ENDPOINT = "/status";
    private static final String SEARCH_TOKEN_ENDPOINT = "/searchtoken"; // Ejercicio 5

    private final int port;       // puerto en el que escucha el servidor
    private HttpServer server;    // objeto que implementa un servidor HTTP sencillo

    public static void main(String[] args) {
        int serverPort = 8080; // puerto por defecto
        // Si se pasa un puerto en la linea de comandos, se usa ese
        if (args.length == 1) {
            serverPort = Integer.parseInt(args[0]);
        }

        // Se instancia el servidor y se ejecuta su metodo principal
        WebServer webServer = new WebServer(serverPort);
        webServer.startServer();

        System.out.println("Servidor escuchando en el puerto " + serverPort);
    }

    // Constructor: recibe el puerto e inicializa la variable privada port
    public WebServer(int port) {
        this.port = port;
    }

    public void startServer() {
        try {
            // Crea una instancia de socket TCP vinculada a una IP y al puerto port.
            // El segundo parametro es el tamano de la cola de solicitudes pendientes;
            // con 0 se deja la decision al sistema
            this.server = HttpServer.create(new InetSocketAddress(port), 0);
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        // createContext crea un HttpContext (mapeo entre una ruta y un manejador)
        // sin manejador asociado, pero con la ruta relativa asignada
        HttpContext statusContext = server.createContext(STATUS_ENDPOINT);
        HttpContext taskContext = server.createContext(TASK_ENDPOINT);
        HttpContext searchTokenContext = server.createContext(SEARCH_TOKEN_ENDPOINT);

        // setHandler vincula el metodo que implementa el manejador con cada contexto
        statusContext.setHandler(this::handleStatusCheckRequest);
        taskContext.setHandler(this::handleTaskRequest);
        searchTokenContext.setHandler(this::handleSearchTokenRequest);

        // Se establece el ejecutor del servidor: un pool de 8 hilos que se encarga
        // de iniciarlos y asignarles las solicitudes
        server.setExecutor(Executors.newFixedThreadPool(8));
        // Inicia la ejecucion del servidor en un nuevo hilo en segundo plano
        server.start();
    }

    // Manejador del endpoint /task. El argumento exchange encapsula todo lo
    // relacionado con la transaccion HTTP actual entre el servidor y el cliente
    private void handleTaskRequest(HttpExchange exchange) throws IOException {
        // Solo se aceptan solicitudes POST; en otro caso se cierra el exchange
        if (!exchange.getRequestMethod().equalsIgnoreCase("post")) {
            exchange.close();
            return;
        }

        // Se recuperan todos los headers: es un Map de parejas clave-valor
        Headers headers = exchange.getRequestHeaders();

        // Ejercicio 3: numero de headers y todos los pares (key - value)
        System.out.println("Numero de headers recibidos: " + headers.size());
        for (Map.Entry<String, List<String>> header : headers.entrySet()) {
            System.out.println("  " + header.getKey() + " = " + String.join(", ", header.getValue()));
        }

        // Si viene el header X-Test con valor true se envia la respuesta dummy 123
        if (headers.containsKey("X-Test") && headers.get("X-Test").get(0).equalsIgnoreCase("true")) {
            String dummyResponse = "123\n";
            sendResponse(dummyResponse.getBytes(), exchange);
            return;
        }

        // Si viene el header X-Debug con valor true se activa el modo de depuracion
        boolean isDebugMode = false;
        if (headers.containsKey("X-Debug") && headers.get("X-Debug").get(0).equalsIgnoreCase("true")) {
            isDebugMode = true;
        }

        long startTime = System.nanoTime(); // inicio del tiempo de procesamiento

        // getRequestBody recupera el cuerpo del mensaje; aqui vienen los numeros a multiplicar
        byte[] requestBytes = exchange.getRequestBody().readAllBytes();

        // Ejercicio 2: numero de bytes del cuerpo del mensaje y su contenido
        System.out.println("Numero de bytes en el cuerpo del mensaje: " + requestBytes.length);
        System.out.println("Cuerpo del mensaje <" + new String(requestBytes) + ">");

        // Se calcula la multiplicacion de los numeros recibidos
        byte[] responseBytes = calculateResponse(requestBytes);

        long finishTime = System.nanoTime(); // fin del tiempo de procesamiento

        // En modo debug se agrega el tiempo de procesamiento en el header X-Debug-Info
        if (isDebugMode) {
            String debugMessage = formatoTiempo(finishTime - startTime);
            exchange.getResponseHeaders().put("X-Debug-Info", Arrays.asList(debugMessage));
        }

        // Se envia la respuesta al cliente
        sendResponse(responseBytes, exchange);
    }

    // Multiplica los numeros recibidos tomandolos como BigInteger
    private byte[] calculateResponse(byte[] requestBytes) {
        String bodyString = new String(requestBytes);
        String[] stringNumbers = bodyString.split(",");

        BigInteger result = BigInteger.ONE;
        for (String number : stringNumbers) {
            BigInteger bigInteger = new BigInteger(number.trim());
            result = result.multiply(bigInteger);
        }

        return String.format("El resultado de la multiplicacion es %s\n", result).getBytes();
    }

    // Ejercicio 5: manejador del endpoint /searchtoken.
    // Recibe "numeroDeTokens,SUBCADENA" y devuelve cuantas veces aparece la subcadena
    private void handleSearchTokenRequest(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestMethod().equalsIgnoreCase("post")) {
            exchange.close();
            return;
        }

        Headers headers = exchange.getRequestHeaders();
        boolean isDebugMode = headers.containsKey("X-Debug")
                && headers.get("X-Debug").get(0).equalsIgnoreCase("true");

        long startTime = System.nanoTime();

        String body = new String(exchange.getRequestBody().readAllBytes()).trim();
        String[] partes = body.split(",");
        if (partes.length != 2 || partes[1].trim().length() != 3) {
            sendResponse("Formato incorrecto. Se espera: numeroDeTokens,SUB (subcadena de 3 letras)\n".getBytes(), exchange);
            return;
        }

        int n;
        try {
            n = Integer.parseInt(partes[0].trim());
        } catch (NumberFormatException e) {
            sendResponse("El numero de tokens debe ser un entero\n".getBytes(), exchange);
            return;
        }
        String subcadena = partes[1].trim().toUpperCase();

        // Codigo del Ejercicio 1 de la Clase 7: n palabras de 3 letras mayusculas
        // aleatorias separadas por un espacio en un arreglo de tipo char
        char[] cadenota = generarCadenota(n);
        int ocurrencias = buscarSubcadena(cadenota, subcadena);

        long finishTime = System.nanoTime();

        if (isDebugMode) {
            String debugMessage = formatoTiempo(finishTime - startTime);
            exchange.getResponseHeaders().put("X-Debug-Info", Arrays.asList(debugMessage));
        }

        System.out.println("Busqueda de " + subcadena + " en " + n + " tokens: " + ocurrencias + " ocurrencias");
        sendResponse((ocurrencias + "\n").getBytes(), exchange);
    }

    // Genera la cadenota con n tokens de 3 letras mayusculas separados por un espacio
    private char[] generarCadenota(int n) {
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        char[] cadenota = new char[n * 4];
        for (int i = 0; i < n; i++) {
            int base = i * 4;
            cadenota[base]     = (char) ('A' + rnd.nextInt(26));
            cadenota[base + 1] = (char) ('A' + rnd.nextInt(26));
            cadenota[base + 2] = (char) ('A' + rnd.nextInt(26));
            cadenota[base + 3] = ' ';
        }
        return cadenota;
    }

    // Recorre el arreglo contando las apariciones de la subcadena de 3 letras
    private int buscarSubcadena(char[] cadenota, String subcadena) {
        char c0 = subcadena.charAt(0), c1 = subcadena.charAt(1), c2 = subcadena.charAt(2);
        int ocurrencias = 0;
        for (int i = 0; i <= cadenota.length - 3; i++) {
            if (cadenota[i] == c0 && cadenota[i + 1] == c1 && cadenota[i + 2] == c2) {
                ocurrencias++;
            }
        }
        return ocurrencias;
    }

    // Ejercicio 4: convierte el tiempo en nanosegundos a segundos y milisegundos
    private static String formatoTiempo(long nanosegundos) {
        long segundos = nanosegundos / 1_000_000_000L;
        long milisegundos = (nanosegundos / 1_000_000L) % 1000;
        return String.format("La operacion tomo %d nanosegundos = %d segundos con %d milisegundos.",
                nanosegundos, segundos, milisegundos);
    }

    // Manejador del endpoint /status: si la solicitud es GET responde que el servidor esta vivo
    private void handleStatusCheckRequest(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestMethod().equalsIgnoreCase("get")) {
            exchange.close();
            return;
        }

        String responseMessage = "El servidor esta vivo\n";
        sendResponse(responseMessage.getBytes(), exchange);
    }

    // Envia la respuesta: agrega el status code 200 y la longitud de la respuesta,
    // escribe el cuerpo del mensaje en el stream, lo limpia y lo cierra
    private void sendResponse(byte[] responseBytes, HttpExchange exchange) throws IOException {
        exchange.sendResponseHeaders(200, responseBytes.length);
        OutputStream outputStream = exchange.getResponseBody();
        outputStream.write(responseBytes);
        outputStream.flush();
        outputStream.close();
        exchange.close();
    }
}
