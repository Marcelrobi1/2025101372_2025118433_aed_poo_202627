package edu.ufp.inf.projlabyrinth.database;

import edu.ufp.inf.projlabyrinth.entidades.Artefacto;
import edu.ufp.inf.projlabyrinth.entidades.Sala;
import edu.ufp.inf.projlabyrinth.entidades.TipoZona;
import edu.ufp.inf.projlabyrinth.registo.RegistoEvento;
import edu.ufp.inf.projlabyrinth.entidades.EstadoRobo;
import edu.ufp.inf.projlabyrinth.entidades.Robo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**Interface DBGestaoPequisa
 * contem os metodos abstratos para a pesquisa de dados na base de dados
 * */

public interface DBGestaoPesquisasI {
    // Robôs
    List<Robo> pesquisarRobos(String tipo, double bateriaMin, double bateriaMax);
    List<Robo> pesquisarRobosPorVersao(LocalDate de, LocalDate ate);
    List<Robo> pesquisarRobosPorTexto(String texto);
    List<Robo> pesquisarRobosPorModeloEEstado(String modelo, EstadoRobo estado);

    // Artefactos
    List<Artefacto> pesquisarArtefactosPorTipo(String tipo);
    List<Artefacto> pesquisarArtefactosPorPeso(double min, double max);
    List<Artefacto> pesquisarArtefactosPorValor(double min, double max);
    List<Artefacto> pesquisarArtefactosPerigosos(int nivelMin);
    List<Artefacto> pesquisarArtefactosPorDescricao(String texto);

    // Salas
    List<Sala> pesquisarSalasPorZona(TipoZona zona);
    List<Sala> pesquisarSalasPorSeguranca(int min, int max);
    List<Sala> pesquisarSalasPorDataDeteccao(LocalDate de, LocalDate ate);
    List<Sala> pesquisarSalasPorCodigo(String texto);
    List<Sala> pesquisarSalasPorPerigo(double min, double max);

    // Registos
    List<RegistoEvento> pesquisarRegistosPorEnergia(double min, double max);
    List<RegistoEvento> pesquisarRegistosPorPeriodo(LocalDateTime de, LocalDateTime ate);
}