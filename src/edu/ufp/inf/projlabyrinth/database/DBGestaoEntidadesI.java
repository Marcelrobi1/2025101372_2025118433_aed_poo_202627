package edu.ufp.inf.projlabyrinth.database;

import edu.ufp.inf.projlabyrinth.entidades.*;
import edu.ufp.inf.projlabyrinth.registo.RegistoEvento;

import java.util.List;

/**Interface DB gestão de entidades
 * Define os metodos abstratos para inserir remove, editar obter e Listar
 * Robos, Artefactos, Salas e estações*/
public interface DBGestaoEntidadesI {
    //ROBOS

    /**
     * Inserir robo.
     *
     * @param robo o robo a inserir
     * @return true or false se o robo for inserido ou não
     */
    boolean inserirRobo(Robo robo);

    /**
     * Remover robo.
     *
     * @param id o id do robo a remover
     * @return O robo removido
     * */
    Robo removerRobo(int id);

    /**
     * Editar robo.
     *
     * @param id     id do robo a editar
     * @param nome   o nome novo
     * @param modelo o modelo novo
     * @return true or false se o Robo for editado ou não
     */
    boolean editarRobo(int id, String nome, String modelo);

    /**
     * Atulizar bateria
     *
     * @param id do Robo
     * @param valor Valor novo da bateria
     * @return true se mudou; false se o robô não existe
     * @throws IllegalArgumentException se o id for negativo ou a bateria inválida
     * */

    public boolean atualizarBateria(int id, double valor);


    /**
     * Obter robo.
     *
     * @param id o id do robo a obter
     * @return robo obtido
     */
    Robo obterRobo(int id);

    /**
     * Listar robos.
     *
     * @return Lista de robos
     */
    List<Robo> listarRobos();



    /**
     * Listar Robos Arquivados
     * @return Lista de robos arquivados*/
    List<Robo> listarRobosArquivados();

    //ARTEFACTOS
    /**
     * Inserir artefacto
     *
     * @param artefacto O artefacto a inserir
     * @return true or false se o artefacto for inserido ou não
     */
    boolean inserirArtefacto(Artefacto artefacto);

    /**
     * Remover artefacto.
     *
     * @param id o id do artefacto a remover
     * @return o artefacto removido
     */
    Artefacto removerArtefacto(int id);

    /**
     * Editar artefacto.
     *
     * @param id        O id do artefacto a editar
     * @param descricao nova descricao
     * @param peso      novo peso
     * @return true or false se o artefacto for editado ou não
     */
    boolean editarArtefacto(int id, String descricao, double peso );

    /**
     * Obter artefacto.
     *
     * @param id id do artefacto a obter
     * @return o artefacto obtido
     */
    Artefacto obterArtefacto(int id);

    /**
     * Listar artefactos.
     *
     * @return lista de artefactos
     */
    List<Artefacto> listarArtefactos();
    /**
     * Listar artefactos arquivados
     * @return lista de artefactos arquivados*/
    List<Artefacto> listarArtefactosArquivados();


    //Salas
    boolean inserirSala(Sala sala);
    Sala removerSala(int id);
    //public boolean editarSala(int id, Sala novaSala);
    boolean editarSala(int id, int nivelSeguranca, double indicePerigo);
    Sala obterSala(int id);


    List<Sala> listarSalas();

    //Estações
    boolean inserirEstacao(EstacaoManutencao estacaoManutencao);
    EstacaoManutencao removerEstacao(int id);
    boolean editarEstacao(int id, String nome, TipoServico tipoServico);
    EstacaoManutencao obterEstacao(int id);
    List<EstacaoManutencao> listarEstacoes();

    // Registos
    boolean inserirRegisto(RegistoEvento registo);
    RegistoEvento obterRegisto(int id);
    RegistoEvento removerRegisto(int id);
    List<RegistoEvento> listarRegistos();


}