import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class Ejercicio1 {
    public static void main(String[] args) {
        Map<Character, Integer> map = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                new FileInputStream("El_viejo_y_el_mar.txt"), StandardCharsets.UTF_8))) {
            int c;
            while ((c = br.read()) != -1) {
                char ch = (char) c;
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return;
        }

        System.out.println("Numero de caracteres distintos: " + map.size());
        System.out.println(map);
    }
}