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
import java.util.concurrent.Executors;

public class WebServer {
    // Cadenas correspondientes a los dos endpoints del servidor
    private static final String TASK_ENDPOINT = "/task";
    private static final String STATUS_ENDPOINT = "/status";

    private final int port;       // puerto en el que escucha el servidor
    private final int numHilos;   // Ejercicio 1: tamano del pool de hilos
    private HttpServer server;    // objeto que implementa un servidor HTTP sencillo

    public static void main(String[] args) {
        int serverPort = 8080; // puerto por defecto
        int numHilos = 8;      // Ejercicio 1: hilos por defecto
        // Si se pasa un puerto en la linea de comandos, se usa ese
        if (args.length >= 1) {
            serverPort = Integer.parseInt(args[0]);
        }
        // Ejercicio 1: el segundo parametro indica el numero de hilos del pool
        if (args.length >= 2) {
            numHilos = Integer.parseInt(args[1]);
        }

        // Se instancia el servidor y se ejecuta su metodo principal
        WebServer webServer = new WebServer(serverPort, numHilos);
        webServer.startServer();

        System.out.println("Servidor escuchando en el puerto " + serverPort + " con un pool de " + numHilos + " hilo(s)");
    }

    // Constructor: recibe el puerto y el numero de hilos e inicializa las variables privadas
    public WebServer(int port, int numHilos) {
        this.port = port;
        this.numHilos = numHilos;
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

        // setHandler vincula el metodo que implementa el manejador con cada contexto
        statusContext.setHandler(this::handleStatusCheckRequest);
        taskContext.setHandler(this::handleTaskRequest);

        // Se establece el ejecutor del servidor: un pool de numHilos hilos que se
        // encarga de iniciarlos y asignarles las solicitudes (originalmente 8)
        server.setExecutor(Executors.newFixedThreadPool(numHilos));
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
        // Se calcula la multiplicacion de los numeros recibidos
        byte[] responseBytes = calculateResponse(requestBytes);

        // Ejercicio 1: se simula una tarea pesada de 5 segundos
        System.out.println("Atendiendo solicitud en el hilo " + Thread.currentThread().getName());
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        long finishTime = System.nanoTime(); // fin del tiempo de procesamiento

        // En modo debug se agrega el tiempo de procesamiento en el header X-Debug-Info
        if (isDebugMode) {
            String debugMessage = String.format("La operacion tomo %d nanosegundos", finishTime - startTime);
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
