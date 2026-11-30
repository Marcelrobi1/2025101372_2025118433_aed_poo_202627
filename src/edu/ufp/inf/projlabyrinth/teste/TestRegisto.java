package edu.ufp.inf.projlabyrinth.teste; // ajusta para o package exato da pasta dos registos

import edu.ufp.inf.projlabyrinth.registo.RegistoEvento;
import edu.ufp.inf.projlabyrinth.registo.RegistoManutencao;
import edu.ufp.inf.projlabyrinth.registo.RegistoPercurso;
import edu.ufp.inf.projlabyrinth.registo.RegistoRecolha;
import static edu.ufp.inf.projlabyrinth.teste.TestUtil.*;

import java.util.ArrayList;
import java.util.List;

public class TestRegisto {

    public static void TestRegisto() {
        System.out.println("=== TESTES REGISTOS DE EVENTOS ===");

        // 1. Criação válida das 3 subclasses e polimorfismo com descrever()
        RegistoManutencao regManut = null;
        RegistoPercurso regPerc = null;
        RegistoRecolha regRec = null;

        try {
            regManut = new RegistoManutencao("REG-1", "E1", 25.0, 100.0, true, "R1", "S1");
            regPerc = new RegistoPercurso("REG-2", "S1", "S2", "R1");
            regRec = new RegistoRecolha("REG-3", "A1", 12.5, 85.0, "R1", "S2");

            List<RegistoEvento> historico = new ArrayList<>();
            historico.add(regManut);
            historico.add(regPerc);
            historico.add(regRec);

            for (RegistoEvento evento : historico) {
                System.out.println(evento.descrever());
            }
        } catch (Exception e) {
            System.out.println("Erro inesperado na criação válida de registos: " + e.getMessage());
        }

        // 2. Validações da superclasse RegistoEvento (ID, robotId, salaId)
        try {
            RegistoPercurso rIdVazio = new RegistoPercurso(" ", "S1", "S2", "R1");
            System.out.println(rIdVazio);
        } catch (Exception e) {
            System.out.println("Erro esperado (ID vazio): " + e.getMessage());
        }

        try {
            RegistoRecolha rRoboVazio = new RegistoRecolha("REG-4", "A1", 5.0, 10.0, "", "S1");
            System.out.println(rRoboVazio);
        } catch (Exception e) {
            System.out.println("Erro esperado (RobotId vazio): " + e.getMessage());
        }

        try {
            RegistoManutencao rSalaVazia = new RegistoManutencao("REG-5", "E1", 30.0, 100.0, false, "R1", null);
            System.out.println(rSalaVazia);
        } catch (Exception e) {
            System.out.println("Erro esperado (SalaId nulo): " + e.getMessage());
        }

        // 3. Validações específicas de RegistoManutencao (estacaoId, bateriaAntes, bateriaDepois)
        try {
            RegistoManutencao mEstacaoInvalida = new RegistoManutencao("REG-6", " ", 20.0, 100.0, true, "R1", "S1");
            System.out.println(mEstacaoInvalida);
        } catch (Exception e) {
            System.out.println("Erro esperado (EstacaoId vazio): " + e.getMessage());
        }

        try {
            RegistoManutencao mBatNegativa = new RegistoManutencao("REG-7", "E1", -5.0, 100.0, true, "R1", "S1");
            System.out.println(mBatNegativa);
        } catch (Exception e) {
            System.out.println("Erro esperado (Bateria antes < 0): " + e.getMessage());
        }

        try {
            RegistoManutencao mBatAcima100 = new RegistoManutencao("REG-8", "E1", 50.0, 120.0, false, "R1", "S1");
            System.out.println(mBatAcima100);
        } catch (Exception e) {
            System.out.println("Erro esperado (Bateria depois > 100): " + e.getMessage());
        }

        // 4. Validações específicas de RegistoPercurso (salaOrigemId, salaDestinoId)
        try {
            RegistoPercurso pOrigemNula = new RegistoPercurso("REG-9", null, "S2", "R1");
            System.out.println(pOrigemNula);
        } catch (Exception e) {
            System.out.println("Erro esperado (Sala origem nula): " + e.getMessage());
        }

        try {
            RegistoPercurso pDestinoVazio = new RegistoPercurso("REG-10", "S1", "", "R1");
            System.out.println(pDestinoVazio);
        } catch (Exception e) {
            System.out.println("Erro esperado (Sala destino vazia): " + e.getMessage());
        }

        // 5. Validações específicas de RegistoRecolha (artefactoId, pesoRecolhido, valorCientifico)
        try {
            RegistoRecolha recArtVazio = new RegistoRecolha("REG-11", " ", 10.0, 50.0, "R1", "S1");
            System.out.println(recArtVazio);
        } catch (Exception e) {
            System.out.println("Erro esperado (ArtefactoId vazio): " + e.getMessage());
        }

        try {
            RegistoRecolha recPesoNegativo = new RegistoRecolha("REG-12", "A1", -2.0, 50.0, "R1", "S1");
            System.out.println(recPesoNegativo);
        } catch (Exception e) {
            System.out.println("Erro esperado (Peso negativo): " + e.getMessage());
        }

        try {
            RegistoRecolha recValorNegativo = new RegistoRecolha("REG-13", "A1", 10.0, -15.0, "R1", "S1");
            System.out.println(recValorNegativo);
        } catch (Exception e) {
            System.out.println("Erro esperado (Valor científico negativo): " + e.getMessage());
        }

        // 6. Testar Setters com validação e equals()
        try {
            regManut.setBateriaDepois(95.0);
            regManut.setReparado(false);
            System.out.println("Após setters válidos: " + regManut.descrever());

            RegistoManutencao copiaMesmoId = new RegistoManutencao("REG-1", "E9", 10.0, 50.0, false, "R9", "S9");
            System.out.println("Registos da mesma classe com mesmo ID são iguais? " + regManut.equals(copiaMesmoId));
            System.out.println("Registos de classes diferentes são iguais? " + regManut.equals(regPerc));
        } catch (Exception e) {
            System.out.println("Erro inesperado nos setters/equals: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        TestRegisto();
    }
}