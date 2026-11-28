package edu.ufp.inf.projlabyrinth.labirinto;

import edu.princeton.cs.algs4.DirectedEdge;
import edu.ufp.inf.projlabyrinth.entidades.TipoPeso;

import java.util.HashMap;

public class LabirintoEdge extends DirectedEdge implements  GestaoGrafoI {

    Labirinto labirinto;
    HashMap<TipoPeso, Double> pesos = new HashMap<>();

    public LabirintoEdge(int v, int w, double weight) {
        super(v, w, weight);
    }

    @Override
    public double weight() {
        /*switch (labirinto.tipoPesoSeleccionado){
            case DISTANCIA: this.pesos.get(TipoPeso.DISTANCIA).doubleValue();
        }*/
        return this.pesos.get(labirinto.tipoPesoSeleccionado).doubleValue();
    }
}
