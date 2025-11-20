package arboleswj;

import java.util.*;

public class Grafo {

    private Map<Estacion, List<Arista>> adyacencia = new HashMap<>();

    public void agregarEstacion(Estacion e) {
        adyacencia.putIfAbsent(e, new ArrayList<>());
    }

    public void agregarConexion(Estacion origen, Estacion destino, int tiempo) {
        adyacencia.get(origen).add(new Arista(origen, destino, tiempo));
        adyacencia.get(destino).add(new Arista(destino, origen, tiempo)); // es bidireccional
    }

    public Map<Estacion, List<Arista>> getAdyacencia() {
        return adyacencia;
    }
}
