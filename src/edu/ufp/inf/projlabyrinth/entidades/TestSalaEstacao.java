package edu.ufp.inf.projlabyrinth.entidades;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Testes estáticos de Sala e EstacaoManutencao (que é uma Sala).
 * Cada teste imprime [OK] ou [FALHOU] com o esperado e o obtido; no fim mostra o total de falhas.
 */
public class TestSalaEstacao {

    private static final LocalDate DATA = LocalDate.of(2026, 11, 1);
    private static int falhas = 0;

    /**
     * Compara o resultado esperado com o obtido e imprime [OK] ou [FALHOU].
     * @param descricao descrição do teste
     * @param esperado valor esperado
     * @param obtido valor obtido
     */
    private static void verificar(String descricao, Object esperado, Object obtido) {
        boolean ok = Objects.equals(esperado, obtido);
        if (!ok) falhas++;
        System.out.println((ok ? "[OK]     " : "[FALHOU] ") + descricao
                + " | esperado: " + esperado + " | obtido: " + obtido);
    }

    /**
     * Executa uma ação e verifica que lança a exceção esperada.
     * Se não lançar nada, ou lançar outra exceção, o teste falha.
     * @param descricao descrição do teste
     * @param esperada classe da exceção esperada
     * @param acao código a executar (escrito como () -> ...)
     */
    private static void verificarExcecao(String descricao, Class<? extends Exception> esperada, Runnable acao) {
        String obtido = "nenhuma exceção";
        try {
            acao.run();
        } catch (Exception e) {
            obtido = e.getClass().getSimpleName();
        }
        verificar(descricao, esperada.getSimpleName(), obtido);
    }

    // ------------------------------------------------------------------ SALAS

    /** Testa a criação de salas e as validações do construtor. */
    public static void testesCriacaoSala() {
        System.out.println("\n== Sala: criação e validações ==");
        Sala segura = new Sala(10, "ZONA-SEG-01", TipoZona.CORREDOR, 2, 25.0, DATA);
        verificar("id", 10, segura.getId());
        verificar("nome", "ZONA-SEG-01", segura.getNome());
        verificar("tipoZona", TipoZona.CORREDOR, segura.getTipoZona());
        verificar("nivelSeguranca", 2, segura.getNivelSeguranca());
        verificar("indicePerigo", 25.0, segura.getIndicePerigo());
        verificar("dataDeteccao", DATA, segura.getDataDeteccao());
        verificar("listas começam vazias (robôs)", 0, segura.getRobos().size());
        verificar("listas começam vazias (artefactos)", 0, segura.getArtefactos().size());
        verificar("listas começam vazias (eventos)", 0, segura.getEventos().size());

        // Limite do ePerigosa: só é perigosa se o índice for MAIOR que 50
        verificar("ePerigosa índice 25.0", false, segura.ePerigosa());
        verificar("ePerigosa índice 50.0 (limite)", false,
                new Sala(11, "LIM", TipoZona.REATOR, 1, 50.0, DATA).ePerigosa());
        verificar("ePerigosa índice 50.01", true,
                new Sala(12, "LIM2", TipoZona.REATOR, 1, 50.01, DATA).ePerigosa());
        verificar("ePerigosa índice 75.5", true,
                new Sala(13, "PER", TipoZona.REATOR, 5, 75.5, DATA).ePerigosa());

        // Dados inválidos: todos têm de lançar IllegalArgumentException
        verificarExcecao("id negativo", IllegalArgumentException.class,
                () -> new Sala(-5, "COD-1", TipoZona.CORREDOR, 1, 10.0, DATA));
        verificarExcecao("nome nulo", IllegalArgumentException.class,
                () -> new Sala(20, null, TipoZona.CORREDOR, 1, 10.0, DATA));
        verificarExcecao("nome vazio", IllegalArgumentException.class,
                () -> new Sala(21, "   ", TipoZona.CORREDOR, 1, 10.0, DATA));
        verificarExcecao("tipoZona nulo", IllegalArgumentException.class,
                () -> new Sala(22, "COD-2", null, 1, 10.0, DATA));
        verificarExcecao("segurança negativa", IllegalArgumentException.class,
                () -> new Sala(23, "COD-3", TipoZona.CORREDOR, -1, 10.0, DATA));
        verificarExcecao("perigo negativo", IllegalArgumentException.class,
                () -> new Sala(24, "COD-4", TipoZona.CORREDOR, 1, -5.0, DATA));
        verificarExcecao("data nula", IllegalArgumentException.class,
                () -> new Sala(25, "COD-5", TipoZona.CORREDOR, 1, 10.0, null));

        // Segurança = 0 e perigo = 0 são valores válidos (limite)
        Sala zero = new Sala(26, "ZERO", TipoZona.ARMAZEM, 0, 0.0, DATA);
        verificar("segurança 0 e perigo 0 são válidos", 26, zero.getId());
    }

    /** Testa a gestão das listas de robôs e artefactos da sala. */
    public static void testesListasSala() {
        System.out.println("\n== Sala: listas de robôs e artefactos ==");
        Sala sala = new Sala(30, "LAB-30", TipoZona.LABORATORIO, 3, 10.0, DATA);

        // O construtor do Robo já o coloca na sala
        Robo r1 = new RoboExplorador(10, "Scout-10", "MK-1", 80, DATA, sala, 100.0, 10.0);
        verificar("robô criado já está na sala", true, sala.contemRobo(r1));
        verificar("robôs na sala", 1, sala.getRobos().size());

        sala.adicionarRobo(r1);
        verificar("adicionar o mesmo robô outra vez é ignorado", 1, sala.getRobos().size());
        sala.adicionarRobo(null);
        verificar("adicionar robô nulo é ignorado", 1, sala.getRobos().size());
        verificar("contemRobo(null)", false, sala.contemRobo(null));

        sala.getRobos().clear();
        verificar("getRobos devolve uma cópia (clear não afeta a sala)", 1, sala.getRobos().size());

        verificarExcecao("segundo robô com o mesmo id na mesma sala", IllegalArgumentException.class,
                () -> new RoboExplorador(10, "Outro", "MK-1", 80, DATA, sala, 100.0, 10.0));

        Artefacto a1 = new CristalEnergetico(10, "Cristal Teste", 12.0, 3, 2, DATA.atStartOfDay(), 30, 4);
        sala.adicionarArtefacto(a1);
        sala.adicionarArtefacto(a1);
        verificar("artefactos (duplicado ignorado)", 1, sala.getArtefactos().size());
        sala.adicionarArtefacto(null);
        verificar("artefacto nulo ignorado", 1, sala.getArtefactos().size());

        sala.removerArtefacto(a1);
        sala.removerRobo(r1);
        verificar("após remover: artefactos", 0, sala.getArtefactos().size());
        verificar("após remover: robôs", 0, sala.getRobos().size());
        verificar("após remover: contemRobo", false, sala.contemRobo(r1));
        sala.removerRobo(r1);
        verificar("remover um robô que já saiu não dá erro", 0, sala.getRobos().size());
    }

    /** Testa o movimento de um robô entre duas salas. */
    public static void testesMovimento() {
        System.out.println("\n== Robo.mover entre salas ==");
        Sala origem = new Sala(40, "ORIGEM", TipoZona.CORREDOR, 1, 5.0, DATA);
        Sala destino = new Sala(41, "DESTINO", TipoZona.CORREDOR, 1, 5.0, DATA);
        Robo r = new RoboExplorador(40, "Mover-40", "MK-1", 90, DATA, origem, 100.0, 10.0);

        r.mover(destino);
        verificar("saiu da origem", false, origem.contemRobo(r));
        verificar("entrou no destino", true, destino.contemRobo(r));
        verificar("sala atual do robô", destino, r.getSala());

        verificarExcecao("mover para sala nula", IllegalArgumentException.class, () -> r.mover(null));
        r.setEstado(EstadoRobo.INATIVO);
        verificarExcecao("mover robô inativo", IllegalStateException.class, () -> r.mover(origem));
    }

    /** Testa equals, hashCode e toString (a igualdade é pelo id e pela classe). */
    public static void testesEqualsSala() {
        System.out.println("\n== Sala/Estação: equals, hashCode, toString ==");
        Sala a = new Sala(50, "A", TipoZona.CORREDOR, 1, 10.0, DATA);
        Sala mesmoId = new Sala(50, "OUTRO-NOME", TipoZona.REATOR, 9, 99.0, DATA);
        Sala outroId = new Sala(51, "A", TipoZona.CORREDOR, 1, 10.0, DATA);
        EstacaoManutencao estacaoMesmoId =
                new EstacaoManutencao(50, "E", TipoZona.LABORATORIO, 1, 1.0, DATA, TipoServico.CARGA);

        verificar("mesmo id => iguais", true, a.equals(mesmoId));
        verificar("mesmo id => mesmo hashCode", a.hashCode(), mesmoId.hashCode());
        verificar("hashCode é Integer.hashCode(id)", Integer.hashCode(50), a.hashCode());
        verificar("ids diferentes => diferentes", false, a.equals(outroId));
        verificar("equals(null)", false, a.equals(null));
        verificar("equals(si próprio)", true, a.equals(a));
        verificar("Sala e Estação com o mesmo id => diferentes (classes diferentes)", false,
                a.equals(estacaoMesmoId));
        verificar("toString contém o id", true, a.toString().contains("id=50"));
    }

    // --------------------------------------------------------------- ESTAÇÕES

    /** Testa a criação de estações e o facto de uma estação ser uma Sala. */
    public static void testesCriacaoEstacao() {
        System.out.println("\n== Estação: criação e validações ==");
        EstacaoManutencao rep =
                new EstacaoManutencao(1, "Estação Alfa", TipoZona.LABORATORIO, 3, 20.0, DATA, TipoServico.REPARACAO);
        verificar("id", 1, rep.getId());
        verificar("nome", "Estação Alfa", rep.getNome());
        verificar("tipoServico", TipoServico.REPARACAO, rep.getTipoServico());
        verificar("tipoZona herdado da Sala", TipoZona.LABORATORIO, rep.getTipoZona());
        verificar("ePerigosa herdado da Sala", false, rep.ePerigosa());

        Sala comoSala = rep; // polimorfismo: uma estação pode ser usada onde se espera uma Sala
        verificar("estação é uma Sala (instanceof)", true, comoSala instanceof Sala);
        verificar("estação vista como Sala mantém o id", 1, comoSala.getId());

        verificarExcecao("id negativo", IllegalArgumentException.class,
                () -> new EstacaoManutencao(-2, "X", TipoZona.CORREDOR, 1, 1.0, DATA, TipoServico.CARGA));
        verificarExcecao("tipoServico nulo", IllegalArgumentException.class,
                () -> new EstacaoManutencao(3, "X", TipoZona.CORREDOR, 1, 1.0, DATA, null));
        verificarExcecao("nome vazio", IllegalArgumentException.class,
                () -> new EstacaoManutencao(4, "", TipoZona.CORREDOR, 1, 1.0, DATA, TipoServico.CARGA));
        verificarExcecao("tipoZona nulo", IllegalArgumentException.class,
                () -> new EstacaoManutencao(5, "X", null, 1, 1.0, DATA, TipoServico.CARGA));
        verificarExcecao("data nula", IllegalArgumentException.class,
                () -> new EstacaoManutencao(6, "X", TipoZona.CORREDOR, 1, 1.0, null, TipoServico.CARGA));

        rep.setTipoServico(TipoServico.CARGA);
        verificar("setTipoServico", TipoServico.CARGA, rep.getTipoServico());
        verificarExcecao("setTipoServico(null)", IllegalArgumentException.class, () -> rep.setTipoServico(null));
        verificarExcecao("setNome vazio", IllegalArgumentException.class, () -> rep.setNome("  "));
    }

    /** Testa o atendimento: reparação, carga e os casos em que não há nada a fazer. */
    public static void testesAtendimento() {
        System.out.println("\n== Estação: atender robôs ==");
        EstacaoManutencao rep =
                new EstacaoManutencao(1, "Estação Alfa", TipoZona.LABORATORIO, 3, 20.0, DATA, TipoServico.REPARACAO);
        EstacaoManutencao carga =
                new EstacaoManutencao(2, "Estação Beta", TipoZona.LABORATORIO, 3, 20.0, DATA, TipoServico.CARGA);

        // Robô avariado e com bateria fraca, criado dentro da estação de reparação
        Robo r1 = new RoboExplorador(1, "Explorer-1", "MK-1", 35, DATA, rep, 100.0, 15.0);
        r1.setEstado(EstadoRobo.AVARIADO);
        verificar("robô criado na estação está lá", true, rep.contemRobo(r1));

        verificar("reparação: atender devolve true", true, rep.atender(r1));
        verificar("reparação: estado passa a ATIVO", EstadoRobo.ATIVO, r1.getEstado());
        verificar("reparação não carrega a bateria", 35.0, r1.getBateria());
        verificar("histórico do robô tem 1 estação", 1, r1.getEstacoes().size());

        // Para ir à estação de carga o robô tem de se mover (só se move se estiver ATIVO)
        r1.mover(carga);
        verificar("carga: atender devolve true", true, carga.atender(r1));
        verificar("carga: bateria passa a 100", 100.0, r1.getBateria());
        verificar("histórico do robô tem 2 estações", 2, r1.getEstacoes().size());
        verificar("depois de carregar, atender outra vez devolve false", false, carga.atender(r1));

        // Casos em que não há nada a fazer
        Robo ok = new RoboExplorador(2, "Scout-2", "MK-1", 100, DATA, rep, 100.0, 15.0);
        verificar("robô ATIVO com bateria 100 na reparação => false", false, rep.atender(ok));

        Robo avariadoNaCarga = new RoboExplorador(3, "Scout-3", "MK-1", 100, DATA, carga, 100.0, 15.0);
        avariadoNaCarga.setEstado(EstadoRobo.AVARIADO);
        verificar("estação de carga não repara => false", false, carga.atender(avariadoNaCarga));
        verificar("estado continua AVARIADO", EstadoRobo.AVARIADO, avariadoNaCarga.getEstado());

        Robo fraco = new RoboExplorador(4, "Scout-4", "MK-1", 20, DATA, rep, 100.0, 15.0);
        verificar("estação de reparação não carrega => false", false, rep.atender(fraco));
        verificar("bateria continua 20", 20.0, fraco.getBateria());

        // Erros
        verificarExcecao("atender robô nulo", IllegalArgumentException.class, () -> rep.atender(null));

        Sala outra = new Sala(60, "OUTRA", TipoZona.CORREDOR, 1, 1.0, DATA);
        Robo foraDaEstacao = new RoboExplorador(5, "Scout-5", "MK-1", 50, DATA, outra, 100.0, 15.0);
        verificarExcecao("robô noutra sala", IllegalStateException.class, () -> rep.atender(foraDaEstacao));

        Robo inativo = new RoboExplorador(6, "Worker-6", "MK-2", 20, DATA, rep, 120.0, 20.0);
        inativo.setEstado(EstadoRobo.INATIVO);
        verificarExcecao("robô inativo", IllegalStateException.class, () -> rep.atender(inativo));
    }

    public static void main(String[] args) {
        testesCriacaoSala();
        testesListasSala();
        testesMovimento();
        testesEqualsSala();
        testesCriacaoEstacao();
        testesAtendimento();
        System.out.println("\n=== Total de falhas: " + falhas + " ===");
    }
}