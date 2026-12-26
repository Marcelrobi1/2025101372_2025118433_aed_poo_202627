package edu.ufp.inf.projlabyrinth.database;

import edu.princeton.cs.algs4.RedBlackBST;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Índice secundário ordenado sobre uma árvore rubro-negra ({@link RedBlackBST}).
 * <p>A árvore não aceita chaves repetidas, por isso cada chave guarda a lista
 * de entidades com esse valor (por exemplo, todos os robôs com bateria 50).</p>
 * <p>As entidades continuam guardadas na tabela de símbolos principal; o índice
 * só guarda referências para as encontrar depressa por intervalo. O índice
 * lembra-se da chave com que cada entidade entrou, para a poder remover mesmo
 * que o atributo da entidade já tenha mudado.</p>
 *
 * @param <K> tipo da chave de ordenação (tem de ser {@link Comparable})
 * @param <V> tipo da entidade indexada
 */
public class IndiceRB<K extends Comparable<K>, V> {

    /** Árvore: chave → entidades com essa chave. */
    private final RedBlackBST<K, List<V>> arvore = new RedBlackBST<>();

    /** Chave atual de cada entidade indexada. */
    private final HashMap<V, K> chaveAtual = new HashMap<>();

    /**
     * Acrescenta uma entidade com a chave indicada. Se já estava indexada com
     * outra chave, muda de lugar. Custo: O(log n).
     *
     * @param chave    valor de ordenação (não pode ser nulo)
     * @param entidade entidade a indexar (não pode ser nula)
     * @throws IllegalArgumentException se a chave ou a entidade forem nulas
     */
    public void adicionar(K chave, V entidade) {
        if (chave == null || entidade == null) throw new IllegalArgumentException("Chave e entidade não podem ser nulas");
        remover(entidade);
        List<V> lista = arvore.get(chave);
        if (lista == null) {
            lista = new ArrayList<>();
            arvore.put(chave, lista);
        }
        lista.add(entidade);
        chaveAtual.put(entidade, chave);
    }

    /**
     * Remove uma entidade do índice, use a chave que tiver. Se a lista da chave
     * ficar vazia, a chave sai da árvore. Custo: O(log n).
     *
     * @param entidade entidade a remover
     * @return true se a entidade estava no índice
     */
    public boolean remover(V entidade) {
        if (entidade == null) return false;
        K chave = chaveAtual.remove(entidade);
        if (chave == null) return false;
        List<V> lista = arvore.get(chave);
        lista.remove(entidade);
        if (lista.isEmpty()) arvore.delete(chave);
        return true;
    }

    /**
     * Devolve todas as entidades com chave entre {@code lo} e {@code hi} (limites incluídos),
     * por ordem crescente de chave. Custo: O(log n + resultados).
     *
     * @param lo limite inferior
     * @param hi limite superior
     * @return lista das entidades no intervalo (vazia se {@code lo > hi})
     * @throws IllegalArgumentException se algum limite for nulo
     */
    public List<V> intervalo(K lo, K hi) {
        if (lo == null || hi == null) throw new IllegalArgumentException("Limites não podem ser nulos");
        List<V> resultado = new ArrayList<>();
        if (lo.compareTo(hi) > 0) return resultado;
        for (K chave : arvore.keys(lo, hi)) resultado.addAll(arvore.get(chave));
        return resultado;
    }

    /**
     * Devolve as entidades com exatamente esta chave.
     *
     * @param chave chave a procurar
     * @return lista (vazia se não existir)
     */
    public List<V> obter(K chave) {
        List<V> lista = (chave == null) ? null : arvore.get(chave);
        return lista == null ? new ArrayList<>() : new ArrayList<>(lista);
    }

    /**
     * Devolve a chave com que a entidade está indexada.
     *
     * @param entidade entidade
     * @return chave, ou null se não estiver no índice
     */
    public K chaveDe(V entidade) { return chaveAtual.get(entidade); }

    /**
     * Devolve todas as entidades por ordem crescente de chave.
     *
     * @return lista ordenada
     */
    public List<V> listarOrdenado() {
        List<V> resultado = new ArrayList<>();
        for (K chave : arvore.keys()) resultado.addAll(arvore.get(chave));
        return resultado;
    }

    /**
     * Número de entidades indexadas. Útil para verificar a consistência com a ST principal.
     *
     * @return número de entidades
     */
    public int tamanho() { return chaveAtual.size(); }
}
