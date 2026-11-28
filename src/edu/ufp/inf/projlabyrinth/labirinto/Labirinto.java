package edu.ufp.inf.projlabyrinth.labirinto;
import edu.princeton.cs.algs4.EdgeWeightedDigraph;
import edu.princeton.cs.algs4.SeparateChainingHashST;
import edu.ufp.inf.projlabyrinth.entidades.Sala;


public class Labirinto {
    private final EdgeWeightedDigraph ewd;
    private final SeparateChainingHashST<Integer, Sala> mapSalas = new SeparateChainingHashST<>();
    private TipoPeso pesoSeleccionado = TipoPeso.DISTANCIA;

    public Labirinto(int numSalas) { this.ewd = new EdgeWeightedDigraph(numSalas); }

    public void adicionarSala(Sala s) {
        if (s.getId() >= ewd.V()) throw new IllegalArgumentException("Id fora do intervalo do grafo");
        if (mapSalas.contains(s.getId())) throw new IllegalArgumentException("Id já existe");
        mapSalas.put(s.getId(), s);
    }

    public void adicionarRamo(Sala origem, Sala destino, double distancia, double tempo) {
        ewd.addEdge(new Ramo(this, origem, destino, distancia, tempo));
    }
    public Sala getSala(int id) { return mapSalas.get(id); }
    public EdgeWeightedDigraph getEWD() { return ewd; }
    public TipoPeso getPesoSeleccionado() { return pesoSeleccionado; }
    public void setPesoSeleccionado(TipoPeso p) { this.pesoSeleccionado = p; }
}