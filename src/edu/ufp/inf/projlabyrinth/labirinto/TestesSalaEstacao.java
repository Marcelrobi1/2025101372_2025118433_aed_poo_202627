package edu.ufp.inf.projlabyrinth.labirinto;

import edu.ufp.inf.projlabyrinth.artefacto.Artefacto;
import edu.ufp.inf.projlabyrinth.artefacto.CristalEnergetico;
import edu.ufp.inf.projlabyrinth.robo.EstadoRobo;
import edu.ufp.inf.projlabyrinth.robo.Robo;
import edu.ufp.inf.projlabyrinth.robo.RoboExplorador;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TestesSalaEstacao {

    public static void TestesSalas() {
        System.out.println("\n=== TESTES SALAS ===");

        // 1. Criação válida (sala segura e sala perigosa)
        Sala salaSegura = null;
        Sala salaPerigosa = null;
        try {
            salaSegura = new Sala("S10", "ZONA-SEG-01", TipoZona.values()[0], 2, 25.0, LocalDate.now());
            salaPerigosa = new Sala("S11", "ZONA-PER-01", TipoZona.values()[0], 5, 75.5, LocalDate.now());
            System.out.println("Sala segura criada: " + salaSegura.toString() + " | Perigosa? " + salaSegura.ePerigosa());
            System.out.println("Sala perigosa criada: " + salaPerigosa.toString() + " | Perigosa? " + salaPerigosa.ePerigosa());
        } catch (Exception e) {
            System.out.println("Erro inesperado ao criar sala: " + e.getMessage());
        }

        // 2. ID inválido (vazio)
        try {
            Sala s = new Sala(" ", "COD-1", TipoZona.values()[0], 1, 10.0, LocalDate.now());
            System.out.println(s);
        } catch (Exception e) {
            System.out.println("Erro esperado (ID vazio): " + e.getMessage());
        }

        // 3. Código inválido (nulo)
        try {
            Sala s = new Sala("S12", null, TipoZona.values()[0], 1, 10.0, LocalDate.now());
            System.out.println(s);
        } catch (Exception e) {
            System.out.println("Erro esperado (Código nulo): " + e.getMessage());
        }

        // 4. TipoZona nulo
        try {
            Sala s = new Sala("S13", "COD-2", null, 1, 10.0, LocalDate.now());
            System.out.println(s);
        } catch (Exception e) {
            System.out.println("Erro esperado (TipoZona nulo): " + e.getMessage());
        }

        // 5. Nível de segurança negativo
        try {
            Sala s = new Sala("S14", "COD-3", TipoZona.values()[0], -1, 10.0, LocalDate.now());
            System.out.println(s);
        } catch (Exception e) {
            System.out.println("Erro esperado (Segurança negativa): " + e.getMessage());
        }

        // 6. Índice de perigo negativo
        try {
            Sala s = new Sala("S15", "COD-4", TipoZona.values()[0], 1, -5.0, LocalDate.now());
            System.out.println(s);
        } catch (Exception e) {
            System.out.println("Erro esperado (Perigo negativo): " + e.getMessage());
        }

        // 7. Data de deteção nula
        try {
            Sala s = new Sala("S16", "COD-5", TipoZona.values()[0], 1, 10.0, null);
            System.out.println(s);
        } catch (Exception e) {
            System.out.println("Erro esperado (Data nula): " + e.getMessage());
        }

        // 8. Gestão de listas (Robôs, Artefactos, Estações) e duplicados
        try {
            Robo r1 = new RoboExplorador("R10", "Scout-10", "MK-1", 80.0, LocalDate.now(), salaSegura, 100.0, 10.0);
            salaSegura.adicionarRobo(r1);
            salaSegura.adicionarRobo(r1); // duplicado ignorado
            System.out.println("Robôs na sala (esperado 1): " + salaSegura.getRobos().size() + " | Contém R10? " + salaSegura.contemRobo(r1));

            Artefacto a1 = new CristalEnergetico("A10", "Cristal Teste", 12.0, 3, 2, LocalDateTime.now(), 30, 4);
            salaSegura.adicionarArtefacto(a1);
            salaSegura.adicionarArtefacto(a1); // duplicado ignorado
            System.out.println("Artefactos na sala (esperado 1): " + salaSegura.getArtefactos().size());

            salaSegura.removerArtefacto(a1);
            salaSegura.removerRobo(r1);
            System.out.println("Após remoção -> Robôs: " + salaSegura.getRobos().size() + " | Artefactos: " + salaSegura.getArtefactos().size());
        } catch (Exception e) {
            System.out.println("Erro na gestão de listas da sala: " + e.getMessage());
        }

        // 9. Equals e HashCode pelo ID
        try {
            Sala copiaId = new Sala("S10", "OUTRO-COD", TipoZona.values()[0], 9, 99.0, LocalDate.now());
            System.out.println("Salas com mesmo ID são iguais? " + salaSegura.equals(copiaId));
        } catch (Exception e) {
            System.out.println("Erro no equals: " + e.getMessage());
        }
    }

    public static void TestesEstacoes() {
        System.out.println("=== TESTES ESTAÇÕES ===");
        Sala sala1 = new Sala("S1", "ZONA-A1", TipoZona.values()[0], 3, 20.0, LocalDate.now());
        Sala sala2 = new Sala("S2", "ZONA-B1", TipoZona.values()[0], 1, 10.0, LocalDate.now());

        // 1. Criação válida de Estação de Reparação e Estação de Carga
        EstacaoManutencao estacaoReparacao = null;
        EstacaoManutencao estacaoCarga = null;
        try {
            estacaoReparacao = new EstacaoManutencao("E1", "Estação Alfa", TipoServico.REPARACAO, sala1);
            estacaoCarga = new EstacaoManutencao("E2", "Estação Beta", TipoServico.CARGA, sala1);
            System.out.println("Estação 1 criada: " + estacaoReparacao.toString());
            System.out.println("Estação 2 criada: " + estacaoCarga.toString());
            System.out.println("Estações associadas automaticamente à sala1: " + sala1.getEstacoes().size());
        } catch (Exception e) {
            System.out.println("Erro ao criar estação: " + e.getMessage());
        }

        // 2. ID inválido (vazio)
        try {
            EstacaoManutencao estInvalida = new EstacaoManutencao(" ", "Estação Inválida", TipoServico.CARGA, sala1);
            System.out.println(estInvalida.toString());
        } catch (Exception e) {
            System.out.println("Erro esperado (ID vazio): " + e.getMessage());
        }

        // 3. TipoServico nulo no construtor
        try {
            EstacaoManutencao estSemServico = new EstacaoManutencao("E3", "Estação Gama", null, sala1);
            System.out.println(estSemServico.toString());
        } catch (Exception e) {
            System.out.println("Erro esperado (TipoServico nulo): " + e.getMessage());
        }

        // 4. Sala nula no construtor
        try {
            EstacaoManutencao estSemSala = new EstacaoManutencao("E4", "Estação Delta", TipoServico.CARGA, null);
            System.out.println(estSemSala.toString());
        } catch (Exception e) {
            System.out.println("Erro esperado (Sala nula): " + e.getMessage());
        }

        // 5. Atendimento válido (Reparação + Carga)
        try {
            Robo robo1 = new RoboExplorador("R1", "Explorer-1", "MK-1", 35.0, LocalDate.now(), sala1, 100.0, 15.0);
            sala1.adicionarRobo(robo1);
            robo1.setEstado(EstadoRobo.AVARIADO);

            System.out.println("Antes -> Estado: " + robo1.getEstado() + " | Bateria: " + robo1.getBateria() + "%");

            boolean reparou = estacaoReparacao.atender(robo1);
            System.out.println("Atendido na reparação? " + reparou + " | Novo estado: " + robo1.getEstado());

            boolean carregou = estacaoCarga.atender(robo1);
            System.out.println("Atendido na carga? " + carregou + " | Nova bateria: " + robo1.getBateria() + "%");
            System.out.println("Estações no histórico do robô: " + robo1.getEstacoes().size());
        } catch (Exception e) {
            System.out.println("Erro inesperado no atendimento válido: " + e.getMessage());
        }

        // 6. Atendimento quando o robô já está operacional / carregado (devolve false)
        try {
            Robo roboOk = new RoboExplorador("R2", "Scout-2", "MK-1", 100.0, LocalDate.now(), sala1, 100.0, 15.0);
            sala1.adicionarRobo(roboOk);
            boolean atendido = estacaoCarga.atender(roboOk);
            System.out.println("Atendido com bateria já a 100%? " + atendido);
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        // 7. Atendimento com robô nulo
        try {
            estacaoReparacao.atender(null);
        } catch (Exception e) {
            System.out.println("Erro esperado (Robô nulo): " + e.getMessage());
        }

        // 8. Atendimento com robô noutra sala
        try {
            Robo roboFora = new RoboExplorador("R3", "Rover-3", "MK-2", 50.0, LocalDate.now(), sala2, 120.0, 20.0);
            sala2.adicionarRobo(roboFora);
            estacaoCarga.atender(roboFora);
        } catch (Exception e) {
            System.out.println("Erro esperado (Robô fora da sala): " + e.getMessage());
        }

        // 9. Atendimento com robô INATIVO
        try {
            Robo roboInativo = new RoboExplorador("R4", "Worker-4", "MK-2", 20.0, LocalDate.now(), sala1, 120.0, 20.0);
            sala1.adicionarRobo(roboInativo);
            roboInativo.setEstado(EstadoRobo.INATIVO);
            estacaoReparacao.atender(roboInativo);
        } catch (Exception e) {
            System.out.println("Erro esperado (Robô inativo): " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        TestesEstacoes();
        TestesSalas();
    }
}