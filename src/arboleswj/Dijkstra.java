package arboleswj;

import java.util.*;

public class Dijkstra {

    public static Map<Estacion, Estacion> ruta;
    public static Map<Estacion, Integer> distancias;

    public static void calcularRuta(Grafo grafo, Estacion origen) {
        distancias = new HashMap<>();
        ruta = new HashMap<>();
        PriorityQueue<Estacion> cola = new PriorityQueue<>(Comparator.comparingInt(distancias::get));

        for (Estacion e : grafo.getAdyacencia().keySet()) {
            distancias.put(e, Integer.MAX_VALUE);
        }

        distancias.put(origen, 0);
        cola.add(origen);

        while (!cola.isEmpty()) {
            Estacion actual = cola.poll();

            for (Arista arista : grafo.getAdyacencia().get(actual)) {
                Estacion vecino = arista.getDestino();
                int nuevaDist = distancias.get(actual) + arista.getTiempo();

                if (nuevaDist < distancias.get(vecino)) {
                    distancias.put(vecino, nuevaDist);
                    ruta.put(vecino, actual);
                    cola.add(vecino);
                }
            }
        }
    }

    public static List<Estacion> obtenerRuta(Estacion destino) {
        List<Estacion> camino = new ArrayList<>();

        for (Estacion actual = destino; actual != null; actual = ruta.get(actual)) {
            camino.add(actual);
        }

        Collections.reverse(camino);
        return camino;
    }
}
