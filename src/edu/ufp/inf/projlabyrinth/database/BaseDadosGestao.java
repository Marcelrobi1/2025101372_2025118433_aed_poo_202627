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
    if (!sala.getRobos().isEmpty()) {
      throw new IllegalStateException("Não é possível remover uma sala que ainda contém robôs!");
    }
    salas.delete(id);
    return sala;
  }


  /**
   * Atualiza o nível de segurança e o índice de perigo de uma sala existente.
   *
   * @param id             identificador da sala a editar (não pode ser negativo)
   * @param nivelSeguranca novo nível de segurança da sala
   * @param indicePerigo   novo índice de perigo da sala
   * @return {@code true} se a sala existir e for atualizada; {@code false} se não existir
   * @throws IllegalArgumentException se o id for negativo ou os valores de segurança/perigo forem inválidos
   */
  @Override
   public boolean editarSala(int id, int nivelSeguranca, double indicePerigo){
      verificarId(id);
    Sala sala = salas.get(id);
    if (sala == null) {return false;}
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
    List<Robo> resultado = new ArrayList<>();
    for (Robo r : robosPorBateria.intervalo(bateriaMin, bateriaMax)) {
      if (tipo == null || tipo.isBlank() || r.getClass().getSimpleName().equalsIgnoreCase(tipo)) {
        resultado.add(r);
      }
    }
    return resultado;
  }

  @Override
  public List<Robo> pesquisarRobosPorVersao(LocalDate de, LocalDate ate) {
    if (de == null || ate == null) throw new IllegalArgumentException("As datas não podem ser nulas");
    return robosPorVersao.intervalo(de.toEpochDay(), ate.toEpochDay());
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


  /** Coloca o robô em todos os índices de robôs. @param robo robô a indexar */
  private void indexarRobo(Robo robo) {
    robosPorBateria.adicionar(robo.getBateria(), robo);
    robosPorVersao.adicionar(robo.getVersaoSistema().toEpochDay(), robo);
  }

  /** Tira o robô de todos os índices de robôs. @param robo robô a desindexar */
  private void desindexarRobo(Robo robo) {
    robosPorBateria.remover(robo);
    robosPorVersao.remover(robo);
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
    indexarRobo(robo);
    return true;
  }

  /**
   * Muda a bateria de um robô e mantém o índice de bateria correto.
   * A bateria deve mudar sempre por aqui; se mudar diretamente no robô, o índice fica desatualizado.
   * @param id    id do robô
   * @param valor nova bateria (0 a 100)
   * @return true se mudou; false se o robô não existe
   * @throws IllegalArgumentException se o id for negativo ou a bateria inválida
   */
  @Override
  public boolean atualizarBateria(int id, double valor) {
    verificarId(id);
    Robo robo = robos.get(id);
    if (robo == null) return false;
    robo.setBateria(valor);                  // valida primeiro: se falhar, o índice não muda
    robosPorBateria.adicionar(valor, robo);  // adicionar muda o robô de chave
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
    desindexarRobo(robo);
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
    boolean semPeso = peso <= 0;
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
    for (int id: artefactosArquivados.keys()) lista.add(artefactosArquivados.get(id));
    return lista;
  }

  // Índices secundários (R3): as entidades ficam nas ST; os índices só guardam referências ordenadas
  private final IndiceRB<Double, Robo> robosPorBateria = new IndiceRB<>();

  // LocalDate não serve de chave do RedBlackBST (é Comparable<ChronoLocalDate>, não Comparable<LocalDate>),
  // por isso a data entra como número de dias desde 1970 (toEpochDay), que mantém a mesma ordem
  private final IndiceRB<Long, Robo> robosPorVersao = new IndiceRB<>();

  // REGISTOS

  @Override
  public boolean inserirRegisto(RegistoEvento registo) {
    if (registo == null) {
      throw new IllegalArgumentException("O registo de evento não pode ser nulo!");
    }
    if (registos.contains(registo.getId())) {
      return false;
    }
    registos.put(registo.getId(), registo);

    Sala sala = salas.get(registo.getSalaId());
    if (sala != null) {
      sala.adicionarEvento(registo);
    }
    return true;
  }

  @Override
  public RegistoEvento obterRegisto(int id) {
    verificarId(id);
    if (registos.contains(id)) {
      return registos.get(id);
    }
    return null;
  }

  @Override
  public RegistoEvento removerRegisto(int id) {
    verificarId(id);
    if (!registos.contains(id)) {
      return null;
    }
    RegistoEvento registo = registos.get(id);
    registos.delete(id);
    return registo;
  }

  @Override
  public List<RegistoEvento> listarRegistos() {
    List<RegistoEvento> lista = new ArrayList<>();
    for (int id : registos.keys()) {
      lista.add(registos.get(id));
    }
    return lista;
  }

}