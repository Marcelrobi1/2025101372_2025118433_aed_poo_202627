package edu.ufp.inf.projlabyrinth.teste;

import edu.ufp.inf.projlabyrinth.database.IndiceRB;

import java.util.List;

import static edu.ufp.inf.projlabyrinth.teste.TestUtil.*;

/** Testes estáticos do índice genérico {@link IndiceRB}. */
public class TestIndiceRB {

    /** Testa adicionar, chaves repetidas, intervalo, mudar de chave, remover e tamanho. */
    public static void testIndice() {
        IndiceRB<Double, String> idx = new IndiceRB<>();
        idx.adicionar(50.0, "R1");
        idx.adicionar(80.0, "R2");
        idx.adicionar(50.0, "R3");   // chave repetida: fica na mesma lista
        idx.adicionar(10.0, "R4");

        titulo("IndiceRB: adicionar e intervalo");
        verificar("tamanho 4", 4, idx.tamanho());
        verificar("chave 50 tem 2", List.of("R1", "R3"), idx.obter(50.0));
        verificar("intervalo [40, 90]", List.of("R1", "R3", "R2"), idx.intervalo(40.0, 90.0));
        verificar("limites incluídos [10, 10]", List.of("R4"), idx.intervalo(10.0, 10.0));
        verificar("intervalo vazio [60, 70]", List.of(), idx.intervalo(60.0, 70.0));
        verificar("lo > hi dá vazio", List.of(), idx.intervalo(90.0, 40.0));
        verificar("ordenado", List.of("R4", "R1", "R3", "R2"), idx.listarOrdenado());

        titulo("IndiceRB: mudar de chave");
        idx.adicionar(90.0, "R1");   // R1 passa de 50 para 90
        verificar("R1 saiu da chave 50", List.of("R3"), idx.obter(50.0));
        verificar("R1 está na chave 90", List.of("R1"), idx.obter(90.0));
        verificarDouble("chaveDe(R1)", 90.0, idx.chaveDe("R1"));
        verificar("tamanho continua 4", 4, idx.tamanho());

        titulo("IndiceRB: remover");
        verificar("remover R3", true, idx.remover("R3"));
        verificar("chave 50 desaparece", List.of(), idx.obter(50.0));
        verificar("remover inexistente", false, idx.remover("R9"));
        verificar("tamanho 3", 3, idx.tamanho());
        verificarExcecao("adicionar chave nula", IllegalArgumentException.class, () -> idx.adicionar(null, "X"));
    }

    public static void main(String[] args) {
        iniciar();
        testIndice();
        resumo("Teste do IndiceRB");
    }
}
