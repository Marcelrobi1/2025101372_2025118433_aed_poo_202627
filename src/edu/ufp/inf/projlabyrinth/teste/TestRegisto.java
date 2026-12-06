package edu.ufp.inf.projlabyrinth.teste; // ajusta para o package exato da pasta dos registos

import edu.ufp.inf.projlabyrinth.registo.RegistoEvento;
import edu.ufp.inf.projlabyrinth.registo.RegistoManutencao;
import edu.ufp.inf.projlabyrinth.registo.RegistoPercurso;
import edu.ufp.inf.projlabyrinth.registo.RegistoRecolha;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TestRegisto {

    public static void testRegisto() {
        System.out.println("=== TESTES REGISTOS DE EVENTOS ===");

        LocalDateTime agora = LocalDateTime.now();

        // 1. Criação válida das 3 subclasses e polimorfismo com descrever()
        RegistoManutencao regManut = new RegistoManutencao(1, agora, 10, 20, 30, 25.0, 100.0, true);
        RegistoPercurso regPerc = new RegistoPercurso(2, agora, 10,  15, 20);
        RegistoRecolha regRec = new RegistoRecolha(3, agora, 10, 20, 40, 12.5, 85.0);

        try {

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
            RegistoPercurso rIdVazio = new RegistoPercurso(-1, agora, 10, 15, 20);
            System.out.println(rIdVazio);
        } catch (Exception e) {
            System.out.println("Erro esperado (ID vazio): " + e.getMessage());
        }

        try {
            RegistoRecolha rRoboVazio = new RegistoRecolha(4, agora, -1, 20, 40, 5.0, 10.0);
            System.out.println(rRoboVazio);
        } catch (Exception e) {
            System.out.println("Erro esperado (RobotId vazio): " + e.getMessage());
        }

        try {
            RegistoManutencao rSalaVazia = new RegistoManutencao(5, agora, 10, -1, 30, 30.0, 100.0, false);
            System.out.println(rSalaVazia);
        } catch (Exception e) {
            System.out.println("Erro esperado (SalaId nulo): " + e.getMessage());
        }

        // 3. Validações específicas de RegistoManutencao (estacaoId, bateriaAntes, bateriaDepois)
        try {
            RegistoManutencao mEstacaoInvalida = new RegistoManutencao(6, agora, 10, 20, -1, 20.0, 100.0, true);
            System.out.println(mEstacaoInvalida);
        } catch (Exception e) {
            System.out.println("Erro esperado (EstacaoId vazio): " + e.getMessage());
        }

        try {
            RegistoManutencao mBatNegativa = new RegistoManutencao(7, agora, 10, 20, 30, -5.0, 100.0, true);
            System.out.println(mBatNegativa);
        } catch (Exception e) {
            System.out.println("Erro esperado (Bateria antes < 0): " + e.getMessage());
        }

        try {
            RegistoManutencao mBatAcima100 = new RegistoManutencao(8, agora, 10, 20, 30, 50.0, 120.0, false);
            System.out.println(mBatAcima100);
        } catch (Exception e) {
            System.out.println("Erro esperado (Bateria depois > 100): " + e.getMessage());
        }

        // 4. Validações específicas de RegistoPercurso (salaOrigemId, salaDestinoId)
        try {
            RegistoPercurso pOrigemNula = new RegistoPercurso(9, agora, 10, -1, 20);
            System.out.println(pOrigemNula);
        } catch (Exception e) {
            System.out.println("Erro esperado (Sala origem nula): " + e.getMessage());
        }

        try {
            RegistoPercurso pDestinoVazio = new RegistoPercurso(10, agora, 10, 15, -1);
            System.out.println(pDestinoVazio);
        } catch (Exception e) {
            System.out.println("Erro esperado (Sala destino vazia): " + e.getMessage());
        }

        // 5. Validações específicas de RegistoRecolha (artefactoId, pesoRecolhido, valorCientifico)
        try {
            RegistoRecolha recArtVazio = new RegistoRecolha(11, agora, 10, 20, -1, 10.0, 50.0);
            System.out.println(recArtVazio);
        } catch (Exception e) {
            System.out.println("Erro esperado (ArtefactoId vazio): " + e.getMessage());
        }

        try {
            RegistoRecolha recPesoNegativo = new RegistoRecolha(12, agora, 10, 20, 40, -2.0, 50.0);
            System.out.println(recPesoNegativo);
        } catch (Exception e) {
            System.out.println("Erro esperado (Peso negativo): " + e.getMessage());
        }

        try {
            RegistoRecolha recValorNegativo = new RegistoRecolha(13, agora, 10, 20, 40, 10.0, -15.0);
            System.out.println(recValorNegativo);
        } catch (Exception e) {
            System.out.println("Erro esperado (Valor científico negativo): " + e.getMessage());
        }

        // 6. Testar Setters com validação e equals()
        try {
            regManut.setBateriaDepois(95.0);
            regManut.setReparado(false);
            System.out.println("Após setters válidos: " + regManut.descrever());

            RegistoManutencao copiaMesmoId = new RegistoManutencao(1, agora, 99, 99, 99, 10.0, 50.0, false);
            System.out.println("Registos da mesma classe com mesmo ID são iguais? " + regManut.equals(copiaMesmoId));
            System.out.println("Registos de classes diferentes são iguais? " + regManut.equals(regPerc));
        } catch (Exception e) {
            System.out.println("Erro inesperado nos setters/equals: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        testRegisto();
    }
}