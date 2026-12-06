package edu.ufp.inf.projlabyrinth.database;


import edu.ufp.inf.projlabyrinth.entidades.*;
import edu.ufp.inf.projlabyrinth.registo.RegistoEvento;
import edu.princeton.cs.algs4.SeparateChainingHashST;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * The type Base dados gestao.
 */
public class BaseDadosGestao implements DBGestaoPesquisasI, DBGestaoEntidadesI {
  private final SeparateChainingHashST<Integer, Robo> robos = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<Integer, Sala> salas = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<Integer, EstacaoManutencao> estacoes = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<Integer, Artefacto> artefactos= new SeparateChainingHashST<>();
  private final SeparateChainingHashST<Integer, RegistoEvento> registos = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<Integer, Robo> robosArquivados = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<Integer, Artefacto> artefactosArquivados = new SeparateChainingHashST<>();

  private void verificarId(int id) {
    if (id < 0) throw new IllegalArgumentException("O Id não poder ser negtivo");
  }
  //Sala
  @Override
  public boolean inserirSala(Sala sala) {
    if (sala == null) {
      throw new IllegalArgumentException("Sala não pode ser null");
    }
    if (salas.contains(sala.getId())) {return false;}
    salas.put(sala.getId(), sala);
    return true;
  }

  @Override
  public Sala obterSala(int id) {
    this.verificarId(id);
    if (salas.contains(id)) {return salas.get(id);}
    return null;
  }

  @Override
  public Sala removerSala(int id) {
    this.verificarId(id);
    if (!salas.contains(id)) {return null;}
    Sala sala = salas.get(id);
    salas.delete(id);
    return sala;
  }


  /**POR DEFINIR*/
  @Override
  public boolean editarSala(int id, int nivelSeguranca, double indicePerigo){
    verificarId(id);

    return true;
  }

  @Override
  public List<Sala> listarSalas() {
    List <Sala> listaSalas = new ArrayList<>();
    for (int id : salas.keys()) {
      listaSalas.add(salas.get(id));
    }
    return listaSalas;
  }

  //ESTAÇÕES
  @Override
  public boolean inserirEstacao(EstacaoManutencao estacaoManutencao){
    if (estacaoManutencao == null) throw new IllegalArgumentException("Estação nula");
    if (estacoes.contains(estacaoManutencao.getId())) {return false;}
    estacoes.put(estacaoManutencao.getId(), estacaoManutencao);
    return true;
  }
  @Override
  public EstacaoManutencao obterEstacao(int id) {
    verificarId(id);
    if (estacoes.contains(id)) {return estacoes.get(id);}
    return null;
  }


  @Override
  public EstacaoManutencao removerEstacao(int id) {
    verificarId(id);
    if (!estacoes.contains(id)) {return null;}
    EstacaoManutencao estacaoManutencao = estacoes.get(id);
    estacoes.delete(id);
    return estacaoManutencao;
  }



  @Override
  public List<Robo> pesquisarRobos(String tipo, double bateriaMin, double bateriaMax) {
    return List.of();
  }

  @Override
  public List<Robo> pesquisarRobosPorVersao(LocalDate de, LocalDate ate) {
    return List.of();
  }

  @Override
  public List<Robo> pesquisarRobosPorTexto(String texto) {
    return List.of();
  }

  @Override
  public List<Robo> pesquisarRobosPorModeloEEstado(String modelo, EstadoRobo estado) {
    return List.of();
  }

  @Override
  public List<Artefacto> pesquisarArtefactosPorTipo(String tipo) {
    return List.of();
  }

  @Override
  public List<Artefacto> pesquisarArtefactosPorPeso(double min, double max) {
    return List.of();
  }

  @Override
  public List<Artefacto> pesquisarArtefactosPorValor(double min, double max) {
    return List.of();
  }

  @Override
  public List<Artefacto> pesquisarArtefactosPerigosos(int nivelMin) {
    return List.of();
  }

  @Override
  public List<Artefacto> pesquisarArtefactosPorDescricao(String texto) {
    return List.of();
  }

  @Override
  public List<Sala> pesquisarSalasPorZona(TipoZona zona) {
    return List.of();
  }

  @Override
  public List<Sala> pesquisarSalasPorSeguranca(int min, int max) {
    return List.of();
  }

  @Override
  public List<Sala> pesquisarSalasPorDataDeteccao(LocalDate de, LocalDate ate) {
    return List.of();
  }

  @Override
  public List<Sala> pesquisarSalasPorCodigo(String texto) {
    return List.of();
  }

  @Override
  public List<Sala> pesquisarSalasPorPerigo(double min, double max) {
    return List.of();
  }

  @Override
  public List<RegistoEvento> pesquisarRegistosPorEnergia(double min, double max) {
    return List.of();
  }

  @Override
  public List<RegistoEvento> pesquisarRegistosPorPeriodo(LocalDateTime de, LocalDateTime ate) {
    if (de == null || ate == null) {
      throw new IllegalArgumentException("As datas de início e fim não podem ser nulas");
    }
    if (de.isAfter(ate)) {
      throw new IllegalArgumentException("A data inicial não pode ser posterior à data final");
    }
    List<RegistoEvento> resultado = new ArrayList<>();
    for (int id : registos.keys()) {
      RegistoEvento registo = registos.get(id);
      LocalDateTime data = registo.getTimestamp();
      if (data != null && !data.isBefore(de) && !data.isAfter(ate)) {
        resultado.add(registo);
      }
    }
    return resultado;
  }
  @Override
  public boolean editarEstacao(int id, String nome, TipoServico tipoServico){
    verificarId(id);
    if (!estacoes.contains(id)) {return false;}

    EstacaoManutencao estacaoManutencao = estacoes.get(id);

    if (tipoServico == null) {
      if (nome==null || nome.trim().isBlank()) {
        throw new IllegalArgumentException("Nome nulo, Tipo Invalida ");
      }
      estacaoManutencao.setNome(nome);
      estacoes.put(id, estacaoManutencao);
      return true;
    }
    if (nome==null || nome.trim().isBlank()){
      estacaoManutencao.setTipoServico(tipoServico);
      estacoes.put(id, estacaoManutencao);
      return true;
    }
    estacaoManutencao.setNome(nome);
    estacaoManutencao.setTipoServico(tipoServico);
    estacoes.put(id, estacaoManutencao);
    return true;
  }
  @Override
  public List<EstacaoManutencao> listarEstacoes() {
    List<EstacaoManutencao> listaEstacoes = new ArrayList<>();
    for (int id : estacoes.keys()) {
      listaEstacoes.add(estacoes.get(id));
    }
    return listaEstacoes;
  }

  /**Metodo para inserir robo
   * @param robo não pode ser negativo
   * @throws IllegalArgumentException se o robo for nulo
   * @return false se o robo ja existe na tabela
   * Adiciona o novo Robo se ainda não existe na tabela. Key: id , Value: Robo
   * @return true se o robo for adicionado com exito*/
  @Override
  public boolean inserirRobo(Robo robo) {
    if (robo == null) throw new IllegalArgumentException("Robo nulo");
    if (robos.contains(robo.getId())) return false;
    robos.put(robo.getId(), robo);
    return true;
  }
  /**Metodo para obter o Robo
   *@param id não pode ser negativo
   *@throws IllegalArgumentException se o id for negativo
   * @return Objeto Robo */
  @Override
  public Robo obterRobo(int id) {
    verificarId(id);
    if (robos.contains(id)) {return robos.get(id);}
    return null;
  }
  /**Metodo para remover robos
   * @param id não pode ser negativo
   * @throws IllegalArgumentException se o id for negativo
   * @return robo se existir na tabela senão devolve null
   * */
  @Override
  public Robo removerRobo(int id) {
    verificarId(id);
    if (!robos.contains(id)) return null;
    Robo robo = robos.get(id);
    robos.delete(id);
    robo.getSala().removerRobo(robo);
    robosArquivados.put(id, robo);
    return robo;
  }
  /**Metodo para editar Robos
   * @param id não pode ser nulo ou estar vazio (key para obter o robo)
   * @param nome o nome novo
   * @param modelo o modelo novo
   * @return true se edita o robo for editado, false se o robo não existir na tabela
   * @throws IllegalArgumentException se o id for negativo ou se o nome e o modelo forem null em simultâneo */
  @Override
  public boolean editarRobo(int id, String nome, String modelo){
    verificarId(id);

    if (!robos.contains(id)) return false;

    boolean semNome = nome == null || nome.isBlank();
    boolean semModelo = modelo == null || modelo.isBlank();

    if (semNome && semModelo) throw new IllegalArgumentException("Indique o nome, o modelo ou os dois");

    Robo robo = robos.get(id);

    if (!semNome) robo.setNome(nome);
    if (!semModelo) robo.setModelo(modelo);
    return true;
  }

  /**Metodo para obter a Lista de Robos
   * @return uma lista de objetos de tipo Robo*/
  @Override
  public List<Robo> listarRobos(){
    List<Robo> lista = new ArrayList<>();
    for (int id : robos.keys()) lista.add(robos.get(id));
    return lista;
  }

  public List<Robo> listarRobosArquivados(){
    List<Robo> lista = new ArrayList<>();
    for (int id : robosArquivados.keys()) lista.add(robosArquivados.get(id));
    return lista;
  }

  @Override
  /**Metodo para inserir Artefacto
   * @param artefacto não pode ser nulo
   * @throws IllegalArgumentException se o artefacto for nulo
   * @return false se o artefacto ja existe na tabela
   * Se o artefacto ainda não existe na tabela, adiciona o novo artefacto. Key: id , Value: Robo
   * @return true se o artefacto for adicionado com exito*/
  public boolean inserirArtefacto(Artefacto artefacto) {
    if (artefacto == null) throw new IllegalArgumentException("Artefacto nulo");
    if (artefactos.contains(artefacto.getId())) return false;
    artefactos.put(artefacto.getId(), artefacto);
    return true;
  }

  /**Metodo para remover Artefactos
   * @param id não pode ser negativo
   * @throws IllegalArgumentException se o id for negativo
   * @return Artefacto a, se existir na tabela senão devolve null
   * */
  @Override
  public Artefacto removerArtefacto(int id) {
    verificarId(id);
    Artefacto artefacto = artefactos.get(id);
    if (artefacto == null) return null;
    artefactos.delete(id);

    //Remove o artefacto de cada Robo
    for (int idRobo : robos.keys()) robos.get(idRobo).removerArtefacto(artefacto);
    //Remove o artefacto de cada Sala
    for (int idSala : salas.keys()) salas.get(idSala).removerArtefacto(artefacto);

    artefactosArquivados.put(id, artefacto);
    return artefacto;
  }

  /**Metodo para editar Artefactos
   * @param id não pode ser nul ou estar vazio
   *           key para obter o Artefacto
   * @param descricao a decrição nova
   * @param peso o peso novo
   * @throws IllegalArgumentException se o nome e o modelo forem null em simultâneo ou se o id for negativo
   * @return true se edita o Artefacto exitosamente, false se o robo não existir na tabela
   * */
  @Override
  public boolean editarArtefacto(int id, String descricao, double peso) {
    verificarId(id);

    if  (!artefactos.contains(id)) return false;
    boolean semDescricao = descricao == null || descricao.isBlank();
    boolean semPeso = Double.valueOf(peso).doubleValue() <= peso;

    if (semDescricao && semPeso) throw new IllegalArgumentException("Decrição nula ou vazia e peso ivalido ");

    Artefacto artefacto = artefactos.get(id);

    if (!semPeso) artefacto.setPeso(peso);
    if (!semDescricao) artefacto.setDescricao(descricao);
    return true;
  }

  /**Metodo para obter Artefacto
   *@param id não pode ser negativo
   * @throws IllegalArgumentException se o id for negativo
   *@return Artefacto a */
  @Override
  public Artefacto obterArtefacto(int id) {
    verificarId(id);
    return artefactos.get(id);
  }

  /**Metodo para Listar artefactos
   *
   * @return Lista de artefactps
   * */
  @Override
  public List<Artefacto> listarArtefactos() {
    List<Artefacto> lista = new ArrayList<>();
    for (int id : artefactos.keys()) lista.add(artefactos.get(id));
    return lista;
  }
  /**
   * Metodo para listar artefactos arquivados
   * @return Lista de artefactos arquivados*/
  @Override
  public List<Artefacto> listarArtefactosArquivados() {
    List<Artefacto> lista = new ArrayList<>();
    for (int id: artefactos.keys()) lista.add(artefactos.get(id));
    return lista;
  }

}