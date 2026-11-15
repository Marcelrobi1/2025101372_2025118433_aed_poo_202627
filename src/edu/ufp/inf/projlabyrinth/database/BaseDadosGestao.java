package edu.ufp.inf.projlabyrinth.database;


import edu.ufp.inf.projlabyrinth.artefacto.Artefacto;
import edu.ufp.inf.projlabyrinth.labirinto.EstacaoManutencao;
import edu.ufp.inf.projlabyrinth.labirinto.Sala;
import edu.ufp.inf.projlabyrinth.labirinto.TipoServico;
import edu.ufp.inf.projlabyrinth.robo.Robo;
import edu.princeton.cs.algs4.SeparateChainingHashST;

import java.util.ArrayList;
import java.util.List;

public class BaseDadosGestao implements DBGestaoPesquisas, DBGestaoEntidades {
  private final SeparateChainingHashST<String, Robo> robos = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<String, Sala> salas = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<String, EstacaoManutencao> estacoes = new SeparateChainingHashST<>();
  private final SeparateChainingHashST<String, Artefacto> artefactos= new SeparateChainingHashST<>();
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
  public EstacaoManutencao removerEstacao(String id) {
    if (id == null||id.isBlank()) {
      throw new IllegalArgumentException("Id nulo, Estacao Invalida ");
    }
    if (!estacoes.contains(id)) {return null;}
    EstacaoManutencao estacaoManutencao = estacoes.get(id);
    estacoes.delete(id);
    return estacaoManutencao;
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

}