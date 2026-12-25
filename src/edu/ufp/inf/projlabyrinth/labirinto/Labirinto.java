package edu.ufp.inf.projlabyrinth.labirinto;
import edu.princeton.cs.algs4.EdgeWeightedDigraph;
import edu.princeton.cs.algs4.SeparateChainingHashST;
import edu.ufp.inf.projlabyrinth.entidades.Sala;


/**
 * Clase Labirinto.
 */
public class Labirinto<T extends Sala> {

    private int idCount=0;
    private final EdgeWeightedDigraph ewd;
    private final SeparateChainingHashST<Integer, T> mapSalas = new SeparateChainingHashST<>();
    private TipoPeso pesoSeleccionado = TipoPeso.DISTANCIA;

    /**
     * Construtor do Labirinto.
     *
     * @param numSalas numero de salas que aceita o laberinto
     */
    public Labirinto(int numSalas) { this.ewd = new EdgeWeightedDigraph(numSalas); }

    public int getIdCount() { return this.idCount; }
    public void incrementIdCount() { this.idCount++; }


    /**
     * Adicionar sala.
     *
     * @param s Objeto Sala não pode ser nulo, o id da sala não pode estar fora do intervalo do grafo, não pode haver duas slas iguais dentro do mapa
     */
    public void adicionarSala(T s) {
        if (s == null) throw new IllegalArgumentException("Sala null");
        if (s.getId() >= ewd.V()) throw new IllegalArgumentException("Id fora do intervalo do grafo");
        if (mapSalas.contains(s.getId())) throw new IllegalArgumentException("Id já existe");
        mapSalas.put(s.getId(), s);
    }


    //Ramo sem energia nem perigo
    public void adicionarRamo(Sala origem, Sala destino, double distancia, double tempo) {
        adicionarRamo(origem, destino, distancia, tempo, 0, 0);
    }

    /**
     * Adicionar ramo com os quatro pesos.
     * @param origem    Sala de origem
     * @param destino   Sala de destino
     * @param distancia distancia de origem a destino
     * @param tempo     tempo em percorrer de origem ao destino
     * @param energia   energia gasta no percurso
     * @param perigo    nível de perigo do percurso
     * @throws IllegalArgumentException se alguma sala for nula ou não estiver registada, ou algum peso for inválido
     */
    public void adicionarRamo(Sala origem, Sala destino, double distancia, double tempo, double energia, double perigo) {
        if (origem == null || destino == null) throw new IllegalArgumentException("Origem ou Destino nulo");
        if (this.getSala(origem.getId()) == null || this.getSala(destino.getId()) == null)
            throw new IllegalArgumentException("Sala não registrada");
        ewd.addEdge(new Ramo(this, origem, destino, distancia, tempo, energia, perigo));
    }

    /**
     * Obter sala.
     * Procura a sala no mapa por id
     * @param id identificador da sala
     * @return Sala
     */
    public Sala getSala(int id) { return mapSalas.get(id); }

    /**
     * Obter ewd.
     * Obter a estrutura do grafo
     * @return ewd
     */
    public EdgeWeightedDigraph getEWD() { return ewd; }

    /**
     * Obter peso selecionado.
     *
     * @return O peso selecionado
     */
    public TipoPeso getPesoSeleccionado() { return pesoSeleccionado; }

    /**
     * Selecionar peso.
     *
     * @param p the p
     */
    public void setPesoSeleccionado(TipoPeso p) {
        if (p==null) throw new IllegalArgumentException("Peso nulo");
        this.pesoSeleccionado = p; }
}