package edu.ufp.inf.projlabyrinth.database;


import edu.ufp.inf.projlabyrinth.entidades.Artefacto;
import edu.ufp.inf.projlabyrinth.entidades.EstacaoManutencao;
import edu.ufp.inf.projlabyrinth.entidades.Sala;
import edu.ufp.inf.projlabyrinth.entidades.TipoServico;
import edu.ufp.inf.projlabyrinth.entidades.TipoZona;
import edu.ufp.inf.projlabyrinth.registo.RegistoEvento;
import edu.ufp.inf.projlabyrinth.entidades.EstadoRobo;
import edu.ufp.inf.projlabyrinth.entidades.Robo;
import edu.princeton.cs.algs4.SeparateChainingHashST;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BaseDadosGestao implements DBGestaoPesquisasI, DBGestaoEntidadesI {
  private final SeparateChainingHashST<String, Robo> robos = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<String, Sala> salas = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<String, EstacaoManutencao> estacoes = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<String, Artefacto> artefactos= new SeparateChainingHashST<>();
  private final SeparateChainingHashST<String, RegistoEvento> registos = new SeparateChainingHashST<>();
  //PEDRO: acrescenta aqui as tabelas faltantes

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
  public Sala obterSala(String id) {
    if (id == null||id.isBlank()) {
      throw new IllegalArgumentException("Id nulo, Sala Invalida ");
    }
    if (salas.contains(id)) {return salas.get(id);}
    return null;
  }

  @Override
  public Sala removerSala(String id) {
    if (id == null||id.isBlank()) {
      throw new IllegalArgumentException("Id nulo, Sala Invalida ");
    }
    if (!salas.contains(id)) {return null;}
    Sala sala = salas.get(id);
    salas.delete(id);
    return sala;
  }

  @Override
  public boolean editarSala(String id, int nivelSeguranca, double indicePerigo) {
    return false;
  }

  /**POR DEFINIR*/
  @Override
  public boolean editarSala(String id, int nivelSeguranca, Double indicePerigo){
    if (id == null||id.isBlank()) {
      throw new IllegalArgumentException("Id nulo, Sala Invalida ");
    }
    return true;
  }

  @Override
  public List<Sala> listarSalas() {
    List <Sala> listaSalas = new ArrayList<>();
    for (String id : salas.keys()) {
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
  public EstacaoManutencao obterEstacao(String id) {
    if (id == null||id.isBlank()) {
      throw new IllegalArgumentException("Id nulo, Estacao Invalida ");
    }
    if (estacoes.contains(id)) {return estacoes.get(id);}
    return null;
  }

  @Override
  public List<EstacaoManutencao> listarEstacao() {
    return List.of();
  }

  @Override
  public EstacaoManutencao removerEstacao(String id) {
    if (id == null||id.isBlank()) {
      throw new IllegalArgumentException("Id nulo, Estacao Invalida ");
    }
    if (!estacoes.contains(id)) {return null;}
    EstacaoManutencao estacaoManutencao = estacoes.get(id);
    estacoes.delete(id);
    return estacaoManutencao;
  }

  @Override
  public boolean editarEstacao(String id, String nome, String tipoServico) {
    return false;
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
    for (String id : registos.keys()) {
      RegistoEvento registo = registos.get(id);
      LocalDateTime data = registo.getTimestamp();
      if (data != null && !data.isBefore(de) && !data.isAfter(ate)) {
        resultado.add(registo);
      }
    }
    return resultado;
  }

  boolean editarEstacao(String id, String nome, TipoServico tipoServico){
    if (id == null||id.isBlank()) {
      throw new IllegalArgumentException("Id nulo, Estacao Invalida ");
    }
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

  public List<EstacaoManutencao> listarEstacoes() {
    List<EstacaoManutencao> listaEstacoes = new ArrayList<>();
    for (String id : estacoes.keys()) {
      listaEstacoes.add(estacoes.get(id));
    }
    return listaEstacoes;
  }

  /**Metodo para inserir robo
   * @param robo não pode ser nulo
   * @return false se o robo ja existe na tabela
   * Adiciona o novo Robo. Key: id , Value: Robo
   * @return true se o robo for adicionado com exito*/
  @Override
  public boolean inserirRobo(Robo robo) {
    if (robo == null) throw new IllegalArgumentException("Robo nulo");
    if (robos.contains(robo.getId())) return false;
    robos.put(robo.getId(), robo);
    return true;
  }
  /**Metodo para obter o Robo
   *@param id não pode ser nulo
   * @return Objeto Robo */
  @Override
  public Robo obterRobo(String id) {
    if (id==null || id.isBlank()){
      throw new IllegalArgumentException("Id nulo, Robo invalido");
    }
    if (robos.contains(id)) {return robos.get(id);}
    return null;
  }
  /**Metodo para remover robos
   * @param id não pode ser nulo
   * @return robo se não existir na tabela senao devolve null
   * */
  @Override
  public Robo removerRobo(String id) {
    if (id==null || id.isBlank()){
      throw new IllegalArgumentException("Id nulo, Robo invalido");
    }
    if (!robos.contains(id)){
      return null;
    }
    Robo robo = obterRobo(id);
    robos.delete(id);
    return robo;
  }
  /**Metodo para editar Robos
   * @param id não pode ser nul ou estar vazio
   *           key para obter o robo
   * @param nome se for null edita só o modelo
   * @param modelo se for null edita so
   * @return true se edita o robo exitosamente, false se o robo não existir na tabela
   * @throws IllegalArgumentException se o Id for null ou se parametros nome e modelo forem null em simultaneo */
  @Override
  public boolean editarRobo(String id, String nome, String modelo){
    if (id==null || id.isBlank()){
      throw new IllegalArgumentException("Id nulo, Robo invalido");
    }
    if (!robos.contains(id)){
      return false;
    }

    Robo robo = robos.get(id);

    if (nome==null || nome.isBlank()){
      if (modelo==null || modelo.isBlank()) throw new IllegalArgumentException("Ambos parametros vazios ou nulos");
      robo.setModelo(modelo);
      robos.put(id, robo);
      return true;
    }
    if (modelo==null || modelo.isBlank()){
      robo.setNome(nome);
      robos.put(id, robo);
      return true;
    }
    robo.setNome(nome);
    robo.setModelo(modelo);
    robos.put(id, robo);
    return true;
  }
  /**Metodo para obter a Lista de Robos
   * @return uma lista de objetos de tipo Robo*/
  @Override
  public List<Robo> listarRobos(){
    List<Robo> lista = new ArrayList<>();
    for (String id : robos.keys()){
      lista.add(robos.get(id));
    }
    return lista;
  }

  @Override
  public boolean inserirArtefacto(Artefacto artefacto) {
    return false;
  }

  @Override
  public Artefacto removerArtefacto(String id) {
    return null;
  }

  @Override
  public boolean editarArtefacto(String id, String descicao, double peso) {
    return false;
  }

  @Override
  public Artefacto obterArtefacto(String id) {
    return null;
  }

  @Override
  public List<Artefacto> listarArtefactos() {
    return List.of();
  }

}