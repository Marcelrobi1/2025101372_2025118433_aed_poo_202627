package edu.ufp.inf.projlabyrinth.database;

import edu.ufp.inf.projlabyrinth.entidades.Artefacto;
import edu.ufp.inf.projlabyrinth.entidades.EstacaoManutencao;
import edu.ufp.inf.projlabyrinth.entidades.Sala;
import edu.ufp.inf.projlabyrinth.entidades.Robo;

import java.util.List;

/**Interface DB gestao de entidades
 * Define os metodos abstratos para inserir remove, editar obter e Listar
 * Robos, Artefactos, Salas e estações*/
public interface DBGestaoEntidadesI {
    //Robos
    boolean inserirRobo(Robo robo);
    Robo removerRobo(String id);
    boolean editarRobo(String id, String nome, String modelo);
    Robo obterRobo(String id);
    List<Robo> listarRobos();

    //Artefactos
    boolean inserirArtefacto(Artefacto artefacto);
    Artefacto removerArtefacto(String id);
    boolean editarArtefacto(String id, String descicao, double peso );
    Artefacto obterArtefacto(String id);
    List<Artefacto> listarArtefactos();

    //Salas
    boolean inserirSala(Sala sala);
    Sala removerSala(String id);
    boolean editarSala(String id, int nivelSeguranca, double indicePerigo);
    Sala obterSala(String id);

    boolean editarSala(String id, int nivelSeguranca, Double indicePerigo);

    List<Sala> listarSalas();

    //Estações
    boolean inserirEstacao(EstacaoManutencao estacaoManutencao);
    EstacaoManutencao removerEstacao(String id);
    boolean editarEstacao(String id, String nome, String tipoServico);
    EstacaoManutencao obterEstacao(String id);
    List<EstacaoManutencao> listarEstacao();


}