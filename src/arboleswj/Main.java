package arboleswj;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Grafo metro = new Grafo();

        // Crear estaciones (mínimo 15)
        Estacion e1 = new Estacion("Central");
        Estacion e2 = new Estacion("Norte");
        Estacion e3 = new Estacion("Sur");
        Estacion e4 = new Estacion("Este");
        Estacion e5 = new Estacion("Oeste");
        Estacion e6 = new Estacion("Parque");
        Estacion e7 = new Estacion("Museo");
        Estacion e8 = new Estacion("Universidad");
        Estacion e9 = new Estacion("Aeropuerto");
        Estacion e10 = new Estacion("Terminal");
        Estacion e11 = new Estacion("Hospital");
        Estacion e12 = new Estacion("Mercado");
        Estacion e13 = new Estacion("Estadio");
        Estacion e14 = new Estacion("Villa");
        Estacion e15 = new Estacion("Bosque");

        Estacion[] estaciones = {e1, e2, e3, e4, e5, e6, e7, e8, e9, e10, e11, e12, e13, e14, e15};

        for (Estacion e : estaciones) {
            metro.agregarEstacion(e);
        }

        // Conexiones con tiempos (grafo realista)
        metro.agregarConexion(e1, e2, 5);
        metro.agregarConexion(e2, e8, 7);
        metro.agregarConexion(e8, e6, 6);
        metro.agregarConexion(e6, e4, 4);
        metro.agregarConexion(e4, e1, 8);
        metro.agregarConexion(e1, e5, 6);
        metro.agregarConexion(e5, e7, 5);
        metro.agregarConexion(e7, e12, 4);
        metro.agregarConexion(e12, e10, 6);
        metro.agregarConexion(e10, e9, 7);
        metro.agregarConexion(e9, e3, 10);
        metro.agregarConexion(e3, e11, 5);
        metro.agregarConexion(e11, e13, 6);
        metro.agregarConexion(e13, e14, 5);
        metro.agregarConexion(e14, e15, 4);

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEMA DE TRANSPORTE MASIVO ===");
        System.out.println("Estaciones disponibles:");
        for (Estacion e : estaciones) {
            System.out.println("- " + e.getNombre());
        }

        System.out.print("\nIngrese estación de origen: ");
        String origenTxt = sc.nextLine();

        System.out.print("Ingrese estación de destino: ");
        String destinoTxt = sc.nextLine();

        Estacion origen = null, destino = null;

        for (Estacion e : estaciones) {
            if (e.getNombre().equalsIgnoreCase(origenTxt)) {
                origen = e;
            }
            if (e.getNombre().equalsIgnoreCase(destinoTxt)) {
                destino = e;
            }
        }

        if (origen == null || destino == null) {
            System.out.println("Una de las estaciones no existe.");
            return;
        }

        Dijkstra.calcularRuta(metro, origen);
        List<Estacion> ruta = Dijkstra.obtenerRuta(destino);

        System.out.println("\nRuta óptima:");
        for (Estacion e : ruta) {
            System.out.print(e.getNombre() + " -> ");
        }

        System.out.println("\nTiempo total: " + Dijkstra.distancias.get(destino) + " minutos");
    }
}