package edu.ufp.inf.projlabyrinth.labirinto;

import edu.princeton.cs.algs4.DirectedEdge;
import edu.ufp.inf.projlabyrinth.entidades.Sala;
import java.util.HashMap;

/**
 * Ramo dirigido do labirinto entre duas salas. Guarda um peso por cada TipoPeso;
 * weight() devolve o peso seleccionado no Labirinto, que é o que o DijkstraSP usa.
 */
public class Ramo extends DirectedEdge {
    private final Labirinto labirinto;
    private final HashMap<TipoPeso, Double> pesos = new HashMap<>();

    /**
     * Construtor do Ramo.
     *
     * @param labirinto labirinto
     * @param origem    Sala origem
     * @param destino   Sala destino
     * @param distancia distancia entre origem e destino
     * @param tempo     tempo em percorrer de origem a destino
     */
    public Ramo(Labirinto labirinto, Sala origem, Sala destino, double distancia, double tempo) {
        super(origem.getId(), destino.getId(), distancia);
        if (labirinto == null) throw new IllegalArgumentException("Labirinto não pode ser nulo");
        if (!(distancia >= 0) || !(tempo >= 0))
            throw new IllegalArgumentException("Pesos têm de ser números não negativos");
        this.labirinto = labirinto;
        pesos.put(TipoPeso.DISTANCIA, distancia);
        pesos.put(TipoPeso.TEMPO, tempo);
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

    @Override
    public double weight() {
        switch (labirinto.getPesoSeleccionado()) {
            case DISTANCIA: return pesos.get(TipoPeso.DISTANCIA);
            case TEMPO:     return pesos.get(TipoPeso.TEMPO);
            default: throw new IllegalStateException("Peso não suportado");
        }
    }

    @Override
    public String toString() {
        return from() + "->" + to() + " (dist=" + getDistancia() + ", tempo=" + getTempo() + ")";
    }
}