package edu.ufp.inf.projlabyrinth.labirinto;

import edu.princeton.cs.algs4.DirectedEdge;
import edu.ufp.inf.projlabyrinth.entidades.Sala;
import java.util.HashMap;

/**
 * Ramo dirigido do labirinto entre duas salas. Guarda um peso por cada TipoPeso;
 * weight() devolve o peso seleccionado no Labirinto, que é o que o DijkstraSP usa.
 */
public class Ramo extends DirectedEdge {
    private final Labirinto<?> labirinto;
    private final HashMap<TipoPeso, Double> pesos = new HashMap<>();

    /**
     * Construtor do Ramo.
     *
     * @param labirinto labirinto
     * @param origem    Sala origem
     * @param destino   Sala destino
     * @param distancia distancia entre origem e destino
     * @param tempo     tempo em percorrer de origem a destino
     * @param energia   energia gasta a percorrer o ramo
     * @param perigo    nível de perigo (radiação) do ramo
     * @throws IllegalArgumentException se o labirinto for nulo ou algum peso for negativo ou NaN
     */
    public Ramo(Labirinto<?> labirinto, Sala origem, Sala destino, double distancia, double tempo,
                double energia, double perigo) {
        if (labirinto == null) throw new IllegalArgumentException("Labirinto não pode ser nulo");
        if (!(distancia >= 0) || !(tempo >= 0) || !(energia >= 0) || !(perigo >= 0))
            throw new IllegalArgumentException("Pesos têm de ser números não negativos");

        super(origem.getId(), destino.getId(), distancia);

        this.labirinto = labirinto;
        pesos.put(TipoPeso.DISTANCIA, distancia);
        pesos.put(TipoPeso.TEMPO, tempo);
        pesos.put(TipoPeso.ENERGIA, energia);
        pesos.put(TipoPeso.PERIGO, perigo);
    }

    /**
     * Construtor só com distância e tempo; energia e perigo ficam a 0.
     *
     * @param labirinto labirinto
     * @param origem    Sala origem
     * @param destino   Sala destino
     * @param distancia distancia entre origem e destino
     * @param tempo     tempo em percorrer de origem a destino
     */
    public Ramo(Labirinto<?> labirinto, Sala origem, Sala destino, double distancia, double tempo) {
        this(labirinto, origem, destino, distancia, tempo, 0, 0);
    }

    /**
     * Obter distancia.
     *
     * @return distancia
     */
    public double getDistancia() { return pesos.get(TipoPeso.DISTANCIA); }

    /**
     * Obter tempo.
     *
     * @return tempo
     */
    public double getTempo()     { return pesos.get(TipoPeso.TEMPO); }

    /**
     * Obter energia.
     *
     * @return energia gasta a percorrer o ramo
     */
    public double getEnergia()   { return pesos.get(TipoPeso.ENERGIA); }

    /**
     * Obter perigo.
     *
     * @return nível de perigo do ramo
     */
    public double getPerigo()    { return pesos.get(TipoPeso.PERIGO); }

    @Override
    public double weight() {
        return pesos.get(labirinto.getPesoSeleccionado());
    }

    @Override
    public String toString() {
        return from() + "->" + to() + " (dist=" + getDistancia() + ", tempo=" + getTempo()
                + ", energia=" + getEnergia() + ", perigo=" + getPerigo() + ")";
    }
}