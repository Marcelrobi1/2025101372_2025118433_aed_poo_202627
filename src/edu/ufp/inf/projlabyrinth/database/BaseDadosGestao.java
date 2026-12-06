package edu.ufp.inf.projlabyrinth.database;


import edu.ufp.inf.projlabyrinth.entidades.*;
import edu.ufp.inf.projlabyrinth.registo.RegistoEvento;
import edu.princeton.cs.algs4.SeparateChainingHashST;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BaseDadosGestao implements DBGestaoPesquisasI, DBGestaoEntidadesI {
  private final SeparateChainingHashST<Integer, Robo> robos = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<Integer, Sala> salas = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<Integer, Artefacto> artefactos= new SeparateChainingHashST<>();
  private final SeparateChainingHashST<Integer, RegistoEvento> registos = new SeparateChainingHashST<>();
  //PEDRO: acrescenta aqui as tabelas faltantes

  private void verificarId(int id) {
    if (id < 0) throw new IllegalArgumentException("Id nulo, entidade invalida!");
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
    if (!sala.getRobos().isEmpty()) {
      throw new IllegalStateException("Não é possível remover uma sala que ainda contém robôs!");
    }
    salas.delete(id);
    return sala;
  }


  /**POR DEFINIR*/
  @Override
  public boolean editarSala(int id, int nivelSeguranca, double indicePerigo){
    verificarId(id);
    Sala sala = salas.get(id);
    if (salas == null) {return false;}
    sala.setNivelSeguranca(nivelSeguranca);
    sala.setIndicePerigo(indicePerigo);
    return true;
  }


  /**
   * Lista todas as salas registadas na base de dados, incluindo estações de manutenção
   * (uma vez que {@link EstacaoManutencao} estende {@link Sala}).
   * @return lista com todas as salas presentes na base de dados
   */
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
    if (salas.contains(estacaoManutencao.getId())) {return false;}
    salas.put(estacaoManutencao.getId(), estacaoManutencao);
    return true;
  }
  @Override
  public EstacaoManutencao obterEstacao(int id) {
    verificarId(id);
    Sala s = salas.get(id);
    if (s instanceof EstacaoManutencao) {
      return (EstacaoManutencao) s;
    }
    return null;
  }


  @Override
  public EstacaoManutencao removerEstacao(int id) {
    verificarId(id);
    Sala s = salas.get(id);
    if (!(s instanceof EstacaoManutencao)) {
      return null;
    }
    if (!s.getRobos().isEmpty()) {
      throw new IllegalStateException("Não é possível remover a estação de manutenção, pois existem robôs presentes.");
    }
    salas.delete(id);
    return (EstacaoManutencao) s;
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
    EstacaoManutencao estacaoManutencao = obterEstacao(id);
    if (estacaoManutencao == null) {
      return false;
    }
    boolean nomeVazio = (nome == null || nome.trim().isBlank());
    if (nomeVazio && tipoServico == null) {
      throw new IllegalArgumentException("Ambos os parâmetros são nulos ou inválidos");
    }
    if (!nomeVazio) {
      estacaoManutencao.setNome(nome);
    }
    if (tipoServico != null) {
      estacaoManutencao.setTipoServico(tipoServico);
    }
    return true;
  }
  @Override
  public List<EstacaoManutencao> listarEstacoes() {
    List<EstacaoManutencao> listaEstacoes = new ArrayList<>();
    for (int id : salas.keys()) {
      Sala s = salas.get(id);
      if (s instanceof EstacaoManutencao) {
        listaEstacoes.add((EstacaoManutencao) s);
      }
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
  public Robo obterRobo(int id) {
    verificarId(id);
    if (robos.contains(id)) {return robos.get(id);}
    return null;
  }
  /**Metodo para remover robos
   * @param id não pode ser nulo
   * @return robo se não existir na tabela senao devolve null
   * */
  @Override
  public Robo removerRobo(int id) {
    verificarId(id);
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
  public boolean editarRobo(int id, String nome, String modelo){
    verificarId(id);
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
    for (int id : robos.keys()){
      lista.add(robos.get(id));
    }
    return lista;
  }

  @Override
  public boolean inserirArtefacto(Artefacto artefacto) {
    if (artefacto == null) throw new IllegalArgumentException("Artefacto nulo");
    if (artefactos.contains(artefacto.getId())) return false;
    artefactos.put(artefacto.getId(), artefacto);
    return true;
  }

  @Override
  public Artefacto removerArtefacto(int id) {
    verificarId(id);
    Artefacto a = artefactos.get(id);
    if (a != null) artefactos.delete(id);
    return a;
  }

  @Override
  public boolean editarArtefacto(int id, String descricao, double peso) {
    verificarId(id);
    Artefacto a = artefactos.get(id);
    if (a == null) return false;
    a.setDescricao(descricao);
    a.setPeso(peso);
    return true;
  }

  @Override
  public Artefacto obterArtefacto(int id) {
    verificarId(id);
    return artefactos.get(id);
  }

  @Override
  public List<Artefacto> listarArtefactos() {
    List<Artefacto> lista = new ArrayList<>();
    for (int id : artefactos.keys()) lista.add(artefactos.get(id));
    return lista;
  }

}