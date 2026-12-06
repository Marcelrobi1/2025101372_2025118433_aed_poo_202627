package edu.ufp.inf.projlabyrinth.teste;

import edu.ufp.inf.projlabyrinth.database.BaseDadosGestao;
import edu.ufp.inf.projlabyrinth.entidades.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static edu.ufp.inf.projlabyrinth.teste.TestUtil.*;

/**
 * Testes estáticos do CRUD de robôs e artefactos na {@link BaseDadosGestao}.
 */
public class TestBaseDados {

    /** Testa inserir, obter, editar, remover, arquivar e listar robôs. */
    public static void testCRUDRobo() {
        BaseDadosGestao db = new BaseDadosGestao();
        Sala s = new Sala(0, "S0", TipoZona.ARMAZEM, 1, 1.0, LocalDate.now());
        Robo r1 = new RoboExplorador(1, "R1", "RX1", 100, LocalDate.now(), s, 5.0, 4);
        Robo r2 = new RoboTransporte(2, "R2", "RT1", 40, LocalDate.now(), s, 20, 10);
        Robo r3 = new RoboExplorador(3, "R3", "RX1", 0, LocalDate.now(), s, 5.0, 4);

        titulo("\nInserir robô");
        verificar("inserir robô novo", true, db.inserirRobo(r1));
        verificar("inserir o mesmo id outra vez", false, db.inserirRobo(r1));
        verificarExcecao("inserir null", IllegalArgumentException.class, () -> db.inserirRobo(null));

        titulo("\nObter robô");
        verificar("obter robô existente", r1, db.obterRobo(1));
        verificar("obter id inexistente", null, db.obterRobo(99));
        verificarExcecao("obter id negativo", IllegalArgumentException.class, () -> db.obterRobo(-1));

        titulo("\nEditar robô");
        verificar("editar nome e modelo", true, db.editarRobo(1, "R1.0", "RX2"));
        verificar("nome mudou", "R1.0", db.obterRobo(1).getNome());
        verificar("modelo mudou", "RX2", db.obterRobo(1).getModelo());
        verificar("editar só o nome", true, db.editarRobo(1, "Alfa", null));
        verificar("modelo mantém-se", "RX2", db.obterRobo(1).getModelo());
        verificar("editar só o modelo", true, db.editarRobo(1, null, "X"));
        verificar("nome mantém-se", "Alfa", db.obterRobo(1).getNome());
        verificar("editar id inexistente", false, db.editarRobo(99, "A", "B"));
        verificarExcecao("editar com os dois vazios", IllegalArgumentException.class, () -> db.editarRobo(1, " ", null));

        titulo("\nRemover e arquivar robô");
        verificar("remover devolve o robô", r1, db.removerRobo(1));
        verificar("removido já não se obtém", null, db.obterRobo(1));
        verificar("removido saiu da sala", false, s.contemRobo(r1));
        verificar("removido está no arquivo", true, db.listarRobosArquivados().contains(r1));
        verificar("remover inexistente", null, db.removerRobo(99));

        titulo("\nListar robôs");
        db.inserirRobo(r2);
        db.inserirRobo(r3);
        verificar("lista tem 2 robôs", 2, db.listarRobos().size());
        verificar("lista não tem o removido", false, db.listarRobos().contains(r1));
        verificar("robô com bateria 0 é válido", 0.0, db.obterRobo(3).getBateria());
    }

    /** Testa inserir, obter, editar, remover, arquivar e listar artefactos. */
    public static void testCRUDArtefacto() {
        BaseDadosGestao db = new BaseDadosGestao();
        Artefacto a1 = new CristalEnergetico(1, "Cristal azul", 2.0, 50.0, 3, LocalDateTime.now(), 80.0, 5);
        Artefacto a2 = new MaterialRadioativo(2, "Urânio", 1.5, 90.0, 7, LocalDateTime.now(), 40.0, 100.0);

        titulo("\nInserir artefacto");
        verificar("inserir artefacto novo", true, db.inserirArtefacto(a1));
        verificar("inserir o mesmo id outra vez", false, db.inserirArtefacto(a1));
        verificarExcecao("inserir null", IllegalArgumentException.class, () -> db.inserirArtefacto(null));

        titulo("\nObter artefacto");
        verificar("obter existente", a1, db.obterArtefacto(1));
        verificar("obter inexistente", null, db.obterArtefacto(99));
        verificarExcecao("obter id negativo", IllegalArgumentException.class, () -> db.obterArtefacto(-1));

        titulo("\nEditar artefacto");
        verificar("editar descrição e peso", true, db.editarArtefacto(1, "Cristal verde", 3.5));
        verificar("descrição mudou", "Cristal verde", db.obterArtefacto(1).getDescricao());
        verificar("nome acompanha a descrição", "Cristal verde", db.obterArtefacto(1).getNome());
        verificarDouble("peso mudou", 3.5, db.obterArtefacto(1).getPeso());
        verificar("editar id inexistente", false, db.editarArtefacto(99, "X", 1.0));
        verificar("editar só a descrição", true, db.editarArtefacto(1, "X", 0));
        verificar("Descrição mudou", "X", db.obterArtefacto(1).getDescricao());
        verificar("editar só peso", true, db.editarArtefacto(1, "", 1.0));
        verificar("Peso mudou",    1.0, db.obterArtefacto(1).getPeso());

        titulo("\nRemover e arquivar artefacto");
        verificar("remover devolve o artefacto", a1, db.removerArtefacto(1));
        verificar("removido já não se obtém", null, db.obterArtefacto(1));
        verificar("removido está no arquivo", true, db.listarArtefactosArquivados().contains(a1));
        verificar("remover inexistente", null, db.removerArtefacto(99));

        titulo("\nListar artefactos");
        db.inserirArtefacto(a2);
        verificar("lista tem 1 artefacto", 1, db.listarArtefactos().size());
    }

    public static void main(String[] args) {
        iniciar();
        testCRUDRobo();
        testCRUDArtefacto();
        resumo("\nTeste da Base de Dados");
    }
}