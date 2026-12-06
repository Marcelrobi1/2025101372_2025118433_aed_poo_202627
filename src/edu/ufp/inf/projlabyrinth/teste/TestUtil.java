package edu.ufp.inf.projlabyrinth.teste;

import java.util.Objects;

/**
 * Métodos auxiliares partilhados por todos os testes estáticos.
 * Conta quantas verificações foram feitas e quantas falharam.
 */
public final class TestUtil {

    private static final double DELTA = 1e-9;
    private static int total = 0;
    private static int falhas = 0;

    private TestUtil() { }

    /** Zera os contadores; chamar no início de cada classe de testes. */
    public static void iniciar() {
        total = 0;
        falhas = 0;
    }

    /** Imprime um título de secção. */
    public static void titulo(String texto) {
        System.out.println("\n==" + texto + " ==");
    }

    /**
     * Compara o valor esperado com o obtido e imprime [OK] ou [FALHOU].
     */
    public static void verificar(String descricao, Object esperado, Object obtido) {
        registar(Objects.equals(esperado, obtido), descricao, esperado, obtido);
    }

    /** Como verificar, mas para doubles, com tolerância (nunca se comparam doubles com ==). */
    public static void verificarDouble(String descricao, double esperado, double obtido) {
        registar(Math.abs(esperado - obtido) < DELTA, descricao, esperado, obtido);
    }

    /**
     * Verifica que a ação lança a exceção esperada; falha se não lançar nada ou lançar outra.
     * @param acao código a executar, escrito como () -> ...
     */
    public static void verificarExcecao(String descricao, Class<? extends Exception> esperada, Runnable acao) {
        String obtido = "nenhuma exceção";
        try {
            acao.run();
        } catch (Exception e) {
            obtido = e.getClass().getSimpleName();
        }
        verificar(descricao, esperada.getSimpleName(), obtido);
    }

    private static void registar(boolean ok, String descricao, Object esperado, Object obtido) {
        total++;
        if (!ok) falhas++;
        System.out.println((ok ? "[OK]     " : "[FALHOU] ") + descricao
                + " | esperado: " + esperado + " | obtido: " + obtido);
    }

    public static int getTotal() { return total; }
    public static int getFalhas() { return falhas; }

    /** Imprime o resumo da classe de testes. */
    public static void resumo(String nomeTeste) {
        System.out.println("\n**=== " + nomeTeste + ": " + (total - falhas) + "/" + total
                + " OK, falhas: " + falhas + " ===**");
    }
}