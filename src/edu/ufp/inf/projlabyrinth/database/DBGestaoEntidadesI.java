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

    /**
     * Insere uma nova sala na base de dados.
     *
     * @param sala sala a inserir (não pode ser nula)
     * @return {@code true} se a sala foi inserida; {@code false} se já existir uma sala com o mesmo id
     * @throws IllegalArgumentException se a sala for nula
     */
    boolean inserirSala(Sala sala);

    /**
     * Remove uma sala da base de dados pelo seu identificador.
     *
     * @param id identificador da sala a remover (não pode ser negativo)
     * @return a sala removida, ou {@code null} se não existir
     * @throws IllegalArgumentException se o id for negativo
     * @throws IllegalStateException    se a sala ainda contiver robôs
     */
    Sala removerSala(int id);

    /**
     * Atualiza o nível de segurança e o índice de perigo de uma sala existente.
     *
     * @param id             identificador da sala a editar (não pode ser negativo)
     * @param nivelSeguranca novo nível de segurança
     * @param indicePerigo   novo índice de perigo
     * @return {@code true} se a sala foi atualizada; {@code false} se não existir
     * @throws IllegalArgumentException se o id for negativo ou os valores forem inválidos
     */
    boolean editarSala(int id, int nivelSeguranca, double indicePerigo);

    /**
     * Obtém uma sala pelo seu identificador.
     *
     * @param id identificador da sala (não pode ser negativo)
     * @return a sala encontrada, ou {@code null} se não existir
     * @throws IllegalArgumentException se o id for negativo
     */
    Sala obterSala(int id);

    /**
     * Lista todas as salas registadas na base de dados, incluindo estações de manutenção.
     *
     * @return lista de todas as salas
     */
    List<Sala> listarSalas();

    //Estações

    /**
     * Insere uma nova estação de manutenção na base de dados.
     *
     * @param estacaoManutencao estação a inserir (não pode ser nula)
     * @return {@code true} se foi inserida; {@code false} se já existir uma sala/estação com o mesmo id
     * @throws IllegalArgumentException se a estação for nula
     */
    boolean inserirEstacao(EstacaoManutencao estacaoManutencao);

    /**
     * Remove uma estação de manutenção da base de dados pelo seu identificador.
     *
     * @param id identificador da estação a remover (não pode ser negativo)
     * @return a estação removida, ou {@code null} se não existir ou se o id corresponder a uma sala comum
     * @throws IllegalArgumentException se o id for negativo
     * @throws IllegalStateException    se a estação ainda contiver robôs
     */
    EstacaoManutencao removerEstacao(int id);

    /**
     * Edita o nome e/ou o tipo de serviço de uma estação de manutenção existente.
     *
     * @param id          identificador da estação a editar (não pode ser negativo)
     * @param nome        novo nome da estação (pode ser nulo/vazio se apenas o tipo de serviço mudar)
     * @param tipoServico novo tipo de serviço (pode ser nulo se apenas o nome mudar)
     * @return {@code true} se a estação foi atualizada; {@code false} se não existir
     * @throws IllegalArgumentException se o id for negativo ou se ambos os parâmetros forem nulos/inválidos
     */
    boolean editarEstacao(int id, String nome, TipoServico tipoServico);

    /**
     * Obtém uma estação de manutenção pelo seu identificador.
     *
     * @param id identificador da estação (não pode ser negativo)
     * @return a estação encontrada, ou {@code null} se não existir ou não for uma estação
     * @throws IllegalArgumentException se o id for negativo
     */
    EstacaoManutencao obterEstacao(int id);

    /**
     * Lista todas as estações de manutenção registadas na base de dados.
     *
     * @return lista das estações de manutenção
     */
    List<EstacaoManutencao> listarEstacoes();

    // Registos

    /**
     * Insere um registo de evento na base de dados e associa-o à respetiva sala, caso exista.
     *
     * @param registo registo de evento a inserir (não pode ser nulo)
     * @return {@code true} se foi inserido; {@code false} se já existir um registo com o mesmo id
     * @throws IllegalArgumentException se o registo for nulo
     */
    boolean inserirRegisto(RegistoEvento registo);

    /**
     * Obtém um registo de evento pelo seu identificador.
     *
     * @param id identificador do registo (não pode ser negativo)
     * @return o registo encontrado, ou {@code null} se não existir
     * @throws IllegalArgumentException se o id for negativo
     */
    RegistoEvento obterRegisto(int id);

    /**
     * Remove um registo de evento da base de dados pelo seu identificador.
     *
     * @param id identificador do registo a remover (não pode ser negativo)
     * @return o registo removido, ou {@code null} se não existir
     * @throws IllegalArgumentException se o id for negativo
     */
    RegistoEvento removerRegisto(int id);

    /**
     * Lista todos os registos de eventos guardados na base de dados.
     *
     * @return lista de registos de eventos
     */
    List<RegistoEvento> listarRegistos();


}