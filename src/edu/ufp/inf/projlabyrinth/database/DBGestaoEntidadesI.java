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
    Robo removerRobo(int id);
    boolean editarRobo(int id, String nome, String modelo);
    Robo obterRobo(int id);
    List<Robo> listarRobos();

    //Artefactos
    boolean inserirArtefacto(Artefacto artefacto);
    Artefacto removerArtefacto(int id);
    boolean editarArtefacto(int id, String descicao, double peso );
    Artefacto obterArtefacto(int id);
    List<Artefacto> listarArtefactos();

    //Salas
    boolean inserirSala(Sala sala);
    Sala removerSala(int id);
    boolean editarSala(int id, int nivelSeguranca, double indicePerigo);
    Sala obterSala(int id);

    boolean editarSala(int id, int nivelSeguranca, Double indicePerigo);

    List<Sala> listarSalas();

    //Estações
    boolean inserirEstacao(EstacaoManutencao estacaoManutencao);
    EstacaoManutencao removerEstacao(int id);
    boolean editarEstacao(int id, String nome, String tipoServico);
    EstacaoManutencao obterEstacao(int id);
    List<EstacaoManutencao> listarEstacao();



}