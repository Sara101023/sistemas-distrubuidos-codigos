import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Ejercicio2 {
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

        ArrayList<Map.Entry<Character, Integer>> lista = new ArrayList<>(map.entrySet());

        Collections.sort(lista, new Comparator<Map.Entry<Character, Integer>>() {
            @Override
            public int compare(Map.Entry<Character, Integer> a, Map.Entry<Character, Integer> b) {
                return a.getValue().compareTo(b.getValue());
            }
        });

        System.out.println("Numero de caracteres distintos: " + lista.size());
        for (Map.Entry<Character, Integer> e : lista) {
            System.out.println("'" + e.getKey() + "' = " + e.getValue());
        }
    }
}