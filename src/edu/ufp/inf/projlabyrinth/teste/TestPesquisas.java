package edu.ufp.inf.projlabyrinth.teste;

import edu.ufp.inf.projlabyrinth.database.BaseDadosGestao;
import edu.ufp.inf.projlabyrinth.entidades.*;

import java.time.LocalDate;
import java.util.List;

import static edu.ufp.inf.projlabyrinth.teste.TestUtil.*;

/**
 * Testes estáticos das pesquisas (R3) da {@link BaseDadosGestao}.
 */
public class TestPesquisas {

    /** Pesquisa a: robôs por tipo e intervalo de bateria, e por data de versão. */
    public static void testPesquisasRobosA() {
        BaseDadosGestao db = new BaseDadosGestao();
        Sala s = new Sala(0, "S0", TipoZona.ARMAZEM, 1, 1.0, LocalDate.of(2026, 1, 1));
        Robo r1 = new RoboExplorador(1, "Alfa", "RX1", 10, LocalDate.of(2026, 1, 10), s, 5.0, 4);
        Robo r2 = new RoboExplorador(2, "Beta", "RX1", 50, LocalDate.of(2026, 3, 10), s, 5.0, 4);
        Robo r3 = new RoboTransporte(3, "Gama", "RT1", 50, LocalDate.of(2026, 5, 10), s, 20, 10);
        Robo r4 = new RoboTransporte(4, "Delta", "RT1", 80, LocalDate.of(2026, 7, 10), s, 20, 10);
        Robo r5 = new RoboExplorador(5, "Epsilon", "RX2", 100, LocalDate.of(2026, 9, 10), s, 5.0, 4);
        for (Robo r : List.of(r1, r2, r3, r4, r5)) db.inserirRobo(r);

        titulo("Pesquisa a: robôs por tipo e bateria");
        verificar("todos os tipos, [50, 80]", List.of(r2, r3, r4), db.pesquisarRobos(null, 50, 80));
        verificar("só exploradores, [0, 100]", List.of(r1, r2, r5), db.pesquisarRobos("RoboExplorador", 0, 100));
        verificar("só transporte, [50, 50]", List.of(r3), db.pesquisarRobos("robotransporte", 50, 50));
        verificar("limites incluídos [10, 10]", List.of(r1), db.pesquisarRobos("", 10, 10));
        verificar("intervalo vazio [60, 70]", List.of(), db.pesquisarRobos(null, 60, 70));
        verificar("tipo inexistente", List.of(), db.pesquisarRobos("RoboVoador", 0, 100));

        titulo("Pesquisa a: atualizarBateria mantém o índice");
        verificar("atualizarBateria(1, 65)", true, db.atualizarBateria(1, 65));
        verificar("r1 já não está em [0, 20]", List.of(), db.pesquisarRobos(null, 0, 20));
        verificar("r1 aparece em [60, 70]", List.of(r1), db.pesquisarRobos(null, 60, 70));
        verificar("robô inexistente", false, db.atualizarBateria(99, 50));
        verificarExcecao("bateria 150", IllegalArgumentException.class, () -> db.atualizarBateria(1, 150));
        verificar("após o erro r1 continua em 65", List.of(r1), db.pesquisarRobos(null, 65, 65));

        titulo("Pesquisa a: robôs por data de versão");
        verificar("versões de março a julho", List.of(r2, r3, r4),
                db.pesquisarRobosPorVersao(LocalDate.of(2026, 3, 1), LocalDate.of(2026, 7, 31)));
        verificar("sem versões em dezembro", List.of(),
                db.pesquisarRobosPorVersao(LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 31)));

        titulo("Pesquisa a: remover tira dos índices (R4)");
        db.removerRobo(3);
        verificar("r3 já não aparece por bateria", List.of(r2), db.pesquisarRobos(null, 50, 50));
        verificar("r3 já não aparece por versão", List.of(),
                db.pesquisarRobosPorVersao(LocalDate.of(2026, 5, 1), LocalDate.of(2026, 5, 31)));
    }

    public static void main(String[] args) {
        iniciar();
        testPesquisasRobosA();
        resumo("Teste de Pesquisas");
    }
}
