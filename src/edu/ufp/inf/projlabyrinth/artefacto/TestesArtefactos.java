package edu.ufp.inf.projlabyrinth.artefacto;

import edu.ufp.inf.projlabyrinth.database.BaseDadosGestao;

import java.time.LocalDateTime;

public class TestesArtefactos {
    public static void TestesArtefactos() {
        try {
            Artefacto cristal = new CristalEnergetico("1","Cristal energetico de prova",22.5,4,5, LocalDateTime.now(),40, 5);
            System.out.println(cristal.toString());
        } catch (Exception e) {
            System.out.println("Erro ao criar cristal: " + e.getMessage());;
        }
        //Peso Negativo
        try {
            Artefacto cristal = new CristalEnergetico("1","Cristal energetico de prova",-22.5,4,5, LocalDateTime.now(),40, 5);
            System.out.println(cristal.toString());
        } catch (Exception e) {
            System.out.println("Erro ao criar cristal: " + e.getMessage());;
        }
        //Valor cientifico Negativo
        try {
            Artefacto cristal = new CristalEnergetico("1","Cristal energetico de prova",22.5,-4,5, LocalDateTime.now(),40, 5);
            System.out.println(cristal.toString());
        } catch (Exception e) {
            System.out.println("Erro ao criar cristal: " + e.getMessage());;
        }
    }
    public static void main() {
        TestesArtefactos();
    }
}
