package edu.ufp.inf.projlabyrinth.robo;


import edu.ufp.inf.projlabyrinth.artefacto.CristalEnergetico;
import edu.ufp.inf.projlabyrinth.artefacto.MaterialRadioativo;
import edu.ufp.inf.projlabyrinth.labirinto.Sala;
import edu.ufp.inf.projlabyrinth.labirinto.TipoZona;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class TestRobos {

    /**Função auxiliar
     * @param descricao do test a executar
     * @param esperado resultado esperado após da execução
     * @param obtido resultado obtido após da execução
     * A função compara os resultados obtidos, se for true imprime OK e se for false imprime Falhou
     * em qualquer dos casos imprime a descrição, o resutado obtido e esperado*/

    private static void verificar(String descricao, Object esperado, Object obtido) {
        boolean ok = Objects.equals(esperado, obtido);
        System.out.println((ok ? "[OK]     " : "[FALHOU] ") + descricao
                + " | esperado: " + esperado + " | obtido: " + obtido);
    }

    /**Funçao para testar Robo transporte
     * O Robo tenta transportar um artefacto da inferior a sua capacidade de carga: true
     * Se testa se efetivamente caregou o artefacto
     * O Robo tenta transportar mais um artefacto, mas o peso ultrapassa a sua capacidade de carga: false
     * Se testa se o Robo consiguiu carregar o objeto que ultrapassa a sua capacidade
     * Remove o artefacto, então a sua carga atual (zero)
     * Tenta transportar um artefacto null, captura a exceção e imprime-a
     * imprime a descrição do Robo Transportador*/
    public static void testRoboTransporte() {
        System.out.println("== RoboTransporte ==");
        Sala s1 = new Sala("S1", "COR-1", TipoZona.CORREDOR, 5, 3, LocalDate.of(2026, 11, 1));
        RoboTransporte t = new RoboTransporte("R3", "Transporte", "z1000", 80,
                LocalDate.of(2026, 10, 1), s1, 10, 0);
        LocalDateTime data = LocalDate.of(2026, 11, 1).atStartOfDay();
        CristalEnergetico cristal = new CristalEnergetico("A1", "Cristal", 6, 3, 3, data, 5.8, 3);
        MaterialRadioativo radioativo = new MaterialRadioativo("A2", "Material radioativo", 6, 3, 3, data, 5.8, 3);
        CristalEnergetico leve = new CristalEnergetico("A3", "Cristal leve", 1, 3, 3, data, 1.0, 3);


        verificar("cristal (6) cabe na capacidade 10", true, t.transportar(cristal));
        verificar("carga atual passa a 6", 6.0, t.getCargaAtual());
        verificar("material radioativo (6) já não cabe", false, t.transportar(radioativo));
        verificar("a carga continua em 6", 6.0, t.getCargaAtual());

        t.removerArtefacto(cristal);
        verificar("carga volta a 0 depois de remover", 0.0, t.getCargaAtual());

        try {
            t.transportar(null);
            verificar("artefacto nulo", "IllegalArgumentException", "nenhuma exceção");
        } catch (IllegalArgumentException e) {
            verificar("artefacto nulo", "IllegalArgumentException", "IllegalArgumentException");
        }

        t.transportar(leve);
        try {
            t.transportar(leve);
            verificar("artefacto repetido", "IllegalArgumentException", "nenhuma exceção");
        } catch (IllegalArgumentException e) {
            verificar("artefacto repetido", "IllegalArgumentException", "IllegalArgumentException");
        }

        System.out.println(t.descrever());

    }

    /**Função para testa robo explorador
     * O Robo fraco tenta mudar para outra sala, mas a sua bateria e insuficiente
     * capturamos a exceção
     * O Robo forte tenta mudar para outra sala, mas sua bateria e suficiente
     * verificamos se o robo forte mudou efetivamente de sala
     * verificamos se a bateria do robo forte diminuiu logo de se mover de sala
     * imprime a descrição do robo explorador*/
    public static void testRoboExplorador() {
        System.out.println("== RoboExplorador ==");
        Sala s1 = new Sala("S1", "COR-1", TipoZona.CORREDOR, 5, 3, LocalDate.of(2026, 11, 1));
        Sala s2 = new Sala("S2", "LAB-1", TipoZona.LABORATORIO, 4, 2, LocalDate.of(2026, 11, 1));
        RoboExplorador fraco = new RoboExplorador("R1", "Fraco", "z1000", 3, LocalDate.of(2026, 10, 1), s1, 6, 4);
        RoboExplorador forte = new RoboExplorador("R2", "Forte", "z1000", 50, LocalDate.of(2026, 10, 1), s1, 6, 4);

        try {
            fraco.explorar(s2);
            verificar("bateria 3 não pode explorar", "IllegalArgumentException", "nenhuma exceção");
        } catch (IllegalArgumentException e) {
            verificar("bateria 3 não pode explorar", "IllegalArgumentException", "IllegalArgumentException");
        }
        verificar("o robô fraco continua na sala S1", "S1", fraco.getSala().getId());

        forte.explorar(s2);

        verificar("o robô forte chegou à sala S2", "S2", forte.getSala().getId());
        verificar("a bateria desceu 5", 45.0, forte.getBateria());
    }

    /**Função Main onde se executan os testes dos robos*/
    public static void main(String[] args) {
        testRoboExplorador();
        System.out.println("\n");
        testRoboTransporte();
    }
}
