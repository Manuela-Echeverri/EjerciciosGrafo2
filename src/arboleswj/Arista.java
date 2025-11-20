package arboleswj;

public class Arista {

    private Estacion origen;
    private Estacion destino;
    private int tiempo; // en minutos

    public Arista(Estacion origen, Estacion destino, int tiempo) {
        this.origen = origen;
        this.destino = destino;
        this.tiempo = tiempo;
    }

    public Estacion getOrigen() {
        return origen;
    }

    public Estacion getDestino() {
        return destino;
    }

    public int getTiempo() {
        return tiempo;
    }
}
