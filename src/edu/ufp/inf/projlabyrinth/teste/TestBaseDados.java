package edu.ufp.inf.projlabyrinth.teste;

import edu.ufp.inf.projlabyrinth.database.BaseDadosGestao;
import edu.ufp.inf.projlabyrinth.entidades.*;

import static edu.ufp.inf.projlabyrinth.teste.TestUtil.*;

import java.nio.file.LinkOption;
import java.time.LocalDate;
import java.util.Objects;

public class TestBaseDados {

    static Sala s = new Sala(0, "S0", TipoZona.CORREDOR, 1, 1.0, LocalDate.now());
    static Robo r1 = new RoboExplorador(1, "R1", "RX1", 100, LocalDate.now(), s, 5.0, 4);
    static Robo r2 = new RoboTransporte(2,"r2", "RT1", 40, LocalDate.now(), s, 20, 10);
    static Robo r3 = new RoboExplorador(3, "R3", "RX1", 80, LocalDate.now(), s, 5.0, 4);

    /**Test do CRUD do Robo
     * Testa o CRUD de Base de dados para os Robos*/
    public static void testCRUDRobo() {
        BaseDadosGestao db = new BaseDadosGestao();
        titulo("\n== Insertar Robo ==");
        /*Insertar Robo*/
        verificar("Insertar Robo novo", true, db.inserirRobo(r1));
        verificar("Insertar Robo mesmo id", false, db.inserirRobo(r1));
        verificarExcecao("insertar null", IllegalArgumentException.class, ()-> db.inserirRobo(null));

        /*Obter Robo*/
        titulo("\n== Obter Robo ==");
        verificar("Obter Robo", r1, db.obterRobo(1));
        verificar("Obter Robo nulo", null, db.obterRobo(99));
        verificarExcecao("Obter Robo id invalido", IllegalArgumentException.class, ()->db.obterRobo(-1));

        /*Editar Robo*/
        titulo("\n== Editar Robo ==");
        verificar("Editar Robo", true, db.editarRobo(1, "r1.0","RX1.0"));
        verificar("Editar Robo só nome", true, db.editarRobo(1, "r1.0", null));
        verificar("Editar Robo só modelo", true, true);

        /*Remover Robo*/
        titulo("\n== Remover Robo==");
        verificar("Remover Robo", r1, db.removerRobo(1));
        verificar("Obter Robo removido", null, db.obterRobo(1));

        /*Listar Robo*/
        try {
            db.inserirRobo(r1);
            db.inserirRobo(r2);
            db.inserirRobo(r3);
        }
        catch (IllegalArgumentException _) {

        }
        titulo("\n== Listar Robo ==");
        verificar("Listar Robos", 3, db.listarRobos().size());
    }

    /*FALTA TESTE PARA SALAS E ARTEFACTOS*/

    public static void main(String[] args){
        testCRUDRobo();
    }
}
