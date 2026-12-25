package edu.ufp.inf.projlabyrinth.teste;

import edu.princeton.cs.algs4.DijkstraSP;
import edu.princeton.cs.algs4.DirectedEdge;
import edu.ufp.inf.projlabyrinth.entidades.EstacaoManutencao;
import edu.ufp.inf.projlabyrinth.entidades.Sala;
import edu.ufp.inf.projlabyrinth.entidades.TipoServico;
import edu.ufp.inf.projlabyrinth.entidades.TipoZona;
import edu.ufp.inf.projlabyrinth.labirinto.Labirinto;
import edu.ufp.inf.projlabyrinth.labirinto.Ramo;
import edu.ufp.inf.projlabyrinth.labirinto.TipoPeso;
import static edu.ufp.inf.projlabyrinth.teste.TestUtil.*;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Testes estáticos do Labirinto (grafo) e dos Ramos.
 *
 * Grafo usado (a sala 1 é uma estação de manutenção):
 *   0 -> 1  distância 1.0, tempo 4.0
 *   1 -> 2  distância 2.0, tempo 4.0
 *   0 -> 2  distância 5.0, tempo 1.0
 * Por distância o melhor caminho de 0 para 2 é 0->1->2 (custo 3.0);
 * por tempo o melhor caminho é o ramo direto 0->2 (custo 1.0).
 */
public class TestLabirinto {

    private static final LocalDate DATA = LocalDate.of(2026, 11, 1);


    /** Converte o caminho de um DijkstraSP numa String como "0->1, 1->2". */
    private static String caminho(DijkstraSP sp, int destino) {
        if (!sp.hasPathTo(destino)) return "sem caminho";
        StringBuilder sb = new StringBuilder();
        for (DirectedEdge e : sp.pathTo(destino)) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(e.from()).append("->").append(e.to());
        }
        return sb.toString();
    }

    private static Sala sala(int id) {
        return new Sala(id, "SALA-" + id, TipoZona.ARMAZEM, 1, 10.0, DATA);
    }

    /** Constrói o grafo do exemplo: salas 0 e 2, estação 1. */
    private static Labirinto <Sala> criarLabirintoExemplo() {
        Labirinto <Sala> lab = new Labirinto<>(3);
        Sala s0 = sala(0);
        Sala e1 = new EstacaoManutencao(1, "Estação", TipoZona.LABORATORIO, 3, 5.0, DATA, TipoServico.CARGA);
        Sala s2 = sala(2);
        lab.adicionarSala(s0);
        lab.adicionarSala(e1);
        lab.adicionarSala(s2);
        lab.adicionarRamo(s0, e1, 1.0, 4.0);
        lab.adicionarRamo(e1, s2, 2.0, 4.0);
        lab.adicionarRamo(s0, s2, 5.0, 1.0);
        return lab;
    }

    // ----------------------------------------------------------------- testes

    /** Testa o registo de salas: limites, duplicados, nulos e consulta por id. */
    public static void testesSalas() {
        titulo("Labirinto: registo de salas");
        Labirinto <Sala> lab = new Labirinto <>(3);
        verificar("número de vértices", 3, lab.getEWD().V());
        verificar("começa sem ramos", 0, lab.getEWD().E());
        verificar("peso por omissão", TipoPeso.DISTANCIA, lab.getPesoSeleccionado());

        Sala s0 = sala(0);
        EstacaoManutencao e1 =
                new EstacaoManutencao(1, "Estação", TipoZona.LABORATORIO, 3, 5.0, DATA, TipoServico.CARGA);
        lab.adicionarSala(s0);
        lab.adicionarSala(e1); // uma estação é uma sala: também pode ser vértice
        verificar("getSala(0)", s0, lab.getSala(0));
        verificar("getSala(1) é a estação", e1, lab.getSala(1));
        verificar("getSala(1) é uma EstacaoManutencao", true, lab.getSala(1) instanceof EstacaoManutencao);
        verificar("getSala de id não registado", null, lab.getSala(2));

        verificarExcecao("sala nula", IllegalArgumentException.class, () -> lab.adicionarSala(null));
        verificarExcecao("id repetido", IllegalArgumentException.class, () -> lab.adicionarSala(sala(0)));
        verificarExcecao("id igual a V (fora do intervalo)", IllegalArgumentException.class,
                () -> lab.adicionarSala(sala(3)));
        verificarExcecao("id muito acima de V", IllegalArgumentException.class,
                () -> lab.adicionarSala(sala(99)));
    }

    /** Testa as validações de adicionarRamo: nenhuma tentativa falhada pode deixar um ramo no grafo. */
    public static void testesValidacaoRamos() {
        titulo("Labirinto: validações de adicionarRamo");
        Labirinto <Sala> lab = new Labirinto<>(3);
        Sala s0 = sala(0);
        Sala s1 = sala(1);
        Sala naoRegistada = sala(2);
        lab.adicionarSala(s0);
        lab.adicionarSala(s1);

        verificarExcecao("origem nula", IllegalArgumentException.class, () -> lab.adicionarRamo(null, s1, 1, 1));
        verificarExcecao("destino nulo", IllegalArgumentException.class, () -> lab.adicionarRamo(s0, null, 1, 1));
        verificarExcecao("destino não registado", IllegalArgumentException.class,
                () -> lab.adicionarRamo(s0, naoRegistada, 1, 1));
        verificarExcecao("origem não registada", IllegalArgumentException.class,
                () -> lab.adicionarRamo(naoRegistada, s1, 1, 1));
        verificarExcecao("distância negativa", IllegalArgumentException.class,
                () -> lab.adicionarRamo(s0, s1, -1, 1));
        verificarExcecao("tempo negativo", IllegalArgumentException.class,
                () -> lab.adicionarRamo(s0, s1, 1, -1));
        verificarExcecao("distância NaN", IllegalArgumentException.class,
                () -> lab.adicionarRamo(s0, s1, Double.NaN, 1));
        verificarExcecao("tempo NaN", IllegalArgumentException.class,
                () -> lab.adicionarRamo(s0, s1, 1, Double.NaN));
        verificar("nenhuma tentativa falhada deixou ramos no grafo", 0, lab.getEWD().E());

        lab.adicionarRamo(s0, s1, 0.0, 0.0);
        verificar("pesos 0 são válidos", 1, lab.getEWD().E());
    }

    /** Testa a estrutura do grafo: número de ramos, adjacências e direção. */
    public static void testesEstrutura() {
        titulo("Labirinto: estrutura do grafo");
        Labirinto<Sala> lab = criarLabirintoExemplo();
        verificar("número de ramos", 3, lab.getEWD().E());

        int saidasDe0 = 0;
        for (DirectedEdge e : lab.getEWD().adj(0)) saidasDe0++;
        verificar("ramos que saem da sala 0", 2, saidasDe0);

        int saidasDe2 = 0;
        for (DirectedEdge e : lab.getEWD().adj(2)) saidasDe2++;
        verificar("ramos que saem da sala 2 (o grafo é dirigido)", 0, saidasDe2);

        DijkstraSP sp = new DijkstraSP(lab.getEWD(), 2);
        verificar("de 2 não se chega a 0 (sentido contrário)", false, sp.hasPathTo(0));
        verificar("caminho de 2 para 0", "sem caminho", caminho(sp, 0));
    }

    /** Testa o peso seleccionado: o mesmo grafo dá caminhos diferentes consoante o peso. */
    public static void testesPesos() {
        titulo("Labirinto: Dijkstra com DISTANCIA e TEMPO");
        Labirinto<Sala> lab = criarLabirintoExemplo();

        // Peso DISTANCIA (por omissão)
        DijkstraSP porDistancia = new DijkstraSP(lab.getEWD(), 0);
        verificarDouble("DISTANCIA: distTo(2)", 3.0, porDistancia.distTo(2));
        verificar("DISTANCIA: caminho 0 -> 2", "0->1, 1->2", caminho(porDistancia, 2));
        verificarDouble("DISTANCIA: distTo(1)", 1.0, porDistancia.distTo(1));
        verificarDouble("DISTANCIA: distTo(0)", 0.0, porDistancia.distTo(0));

        // Mudar o peso
        lab.setPesoSeleccionado(TipoPeso.TEMPO);
        verificar("peso seleccionado", TipoPeso.TEMPO, lab.getPesoSeleccionado());

        // O DijkstraSP anterior NÃO se atualiza: calcula tudo quando é construído
        verificarDouble("DijkstraSP antigo mantém o resultado antigo", 3.0, porDistancia.distTo(2));

        // É preciso criar um novo
        DijkstraSP porTempo = new DijkstraSP(lab.getEWD(), 0);
        verificarDouble("TEMPO: distTo(2)", 1.0, porTempo.distTo(2));
        verificar("TEMPO: caminho 0 -> 2", "0->2", caminho(porTempo, 2));
        verificarDouble("TEMPO: distTo(1)", 4.0, porTempo.distTo(1));

        // Voltar a DISTANCIA
        lab.setPesoSeleccionado(TipoPeso.DISTANCIA);
        verificarDouble("de volta a DISTANCIA: distTo(2)", 3.0, new DijkstraSP(lab.getEWD(), 0).distTo(2));

        verificarExcecao("setPesoSeleccionado(null)", IllegalArgumentException.class,
                () -> lab.setPesoSeleccionado(null));
        verificar("peso não mudou após o erro", TipoPeso.DISTANCIA, lab.getPesoSeleccionado());
    }

    /** Testa ENERGIA e PERIGO: cada peso escolhe um caminho diferente no mesmo grafo. */
    public static void testesQuatroPesos() {
        titulo("Labirinto: Dijkstra com ENERGIA e PERIGO");
        Labirinto<Sala> lab = new Labirinto<>(3);
        Sala s0 = sala(0);
        Sala s1 = sala(1);
        Sala s2 = sala(2);
        lab.adicionarSala(s0);
        lab.adicionarSala(s1);
        lab.adicionarSala(s2);
        //                       dist tempo energia perigo
        lab.adicionarRamo(s0, s1, 1.0, 4.0, 3.0, 9.0);
        lab.adicionarRamo(s1, s2, 2.0, 4.0, 3.0, 9.0);
        lab.adicionarRamo(s0, s2, 5.0, 1.0, 10.0, 1.0);

        lab.setPesoSeleccionado(TipoPeso.ENERGIA);
        DijkstraSP porEnergia = new DijkstraSP(lab.getEWD(), 0);
        verificarDouble("ENERGIA: distTo(2)", 6.0, porEnergia.distTo(2));
        verificar("ENERGIA: caminho 0 -> 2", "0->1, 1->2", caminho(porEnergia, 2));

        lab.setPesoSeleccionado(TipoPeso.PERIGO);
        DijkstraSP porPerigo = new DijkstraSP(lab.getEWD(), 0);
        verificarDouble("PERIGO: distTo(2)", 1.0, porPerigo.distTo(2));
        verificar("PERIGO: caminho 0 -> 2", "0->2", caminho(porPerigo, 2));

        verificarExcecao("energia negativa", IllegalArgumentException.class,
                () -> lab.adicionarRamo(s0, s1, 1, 1, -1, 0));
        verificarExcecao("perigo NaN", IllegalArgumentException.class,
                () -> lab.adicionarRamo(s0, s1, 1, 1, 0, Double.NaN));
    }

    /** Testa o Ramo isolado: getters, weight() e toString. */
    public static void testesRamo() {
        titulo("Ramo");
        Labirinto<Sala> lab = new Labirinto<>(2);
        Sala a = sala(0);
        Sala b = sala(1);
        lab.adicionarSala(a);
        lab.adicionarSala(b);
        Ramo r = new Ramo(lab, a, b, 7.5, 2.5);

        verificar("from", 0, r.from());
        verificar("to", 1, r.to());
        verificarDouble("getDistancia", 7.5, r.getDistancia());
        verificarDouble("getTempo", 2.5, r.getTempo());
        verificarDouble("weight() com DISTANCIA", 7.5, r.weight());
        lab.setPesoSeleccionado(TipoPeso.TEMPO);
        verificarDouble("weight() com TEMPO (muda sem recriar o ramo)", 2.5, r.weight());
        verificar("toString mostra os dois pesos", true,
                r.toString().contains("7.5") && r.toString().contains("2.5"));
        verificarExcecao("labirinto nulo", IllegalArgumentException.class, () -> new Ramo(null, a, b, 1, 1));
    }

    public static void main(String[] args) {
        iniciar();
        testesSalas();
        testesValidacaoRamos();
        testesEstrutura();
        testesPesos();
        testesQuatroPesos();
        testesRamo();
        resumo("Teste de Labirinto");
    }
}