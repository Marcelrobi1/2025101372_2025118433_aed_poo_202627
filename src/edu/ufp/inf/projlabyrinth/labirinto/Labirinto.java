package edu.ufp.inf.projlabyrinth.labirinto;

import edu.princeton.cs.algs4.EdgeWeightedDigraph;
import edu.princeton.cs.algs4.In;
import edu.ufp.inf.projlabyrinth.entidades.Entidade;
import edu.ufp.inf.projlabyrinth.entidades.TipoPeso;

import java.util.HashMap;

public class Labirinto extends EdgeWeightedDigraph {

    TipoPeso tipoPesoSeleccionado;

    //EdgeWeightedDigraph edgeWeightedDigraph;
    HashMap<Integer, Entidade> vertices = new  HashMap<>();


    public Labirinto(int V, int E) {
        super(V, E);
    }

    public Labirinto(In in) {
        super(in);
    }

    public Labirinto(EdgeWeightedDigraph G) {
        super(G);
    }


}
