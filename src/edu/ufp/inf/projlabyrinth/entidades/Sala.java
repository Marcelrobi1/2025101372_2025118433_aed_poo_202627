package edu.ufp.inf.projlabyrinth.entidades;

import edu.ufp.inf.projlabyrinth.registo.RegistoEvento;

import java.util.List;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Representa uma sala do labirinto e gere os robôs, artefactos, estações de
 * manutenção e registos de eventos associados.
 */
public class Sala extends Entidade {

  private TipoZona tipoZona;

  private int nivelSeguranca;

  private double indicePerigo;

  private LocalDate dataDeteccao;

  private List<Robo> robos;

  private List<RegistoEvento> eventos;

  private List<Artefacto> artefactos;


  /**
   * Cria uma sala e inicializa as suas listas de gestão.
   * @param nome da sala, que não pode ser nulo nem vazio
   * @param tipoZona tipo ou categoria da zona, que não pode ser nulo
   * @param nivelSeguranca nível de segurança, que não pode ser negativo
   * @param indicePerigo índice de perigo, que não pode ser negativo
   * @param dataDeteccao data de deteção da sala, que não pode ser nula
   * @throws IllegalArgumentException se algum dos dados obrigatórios for inválido
   */
  public Sala(int id, String nome, TipoZona tipoZona, int nivelSeguranca, double indicePerigo, LocalDate dataDeteccao) {

    // Validações

    if (tipoZona == null) {
      throw new IllegalArgumentException("O tipo de Zona tem de ser definido!");
    }
    if (nivelSeguranca < 0) {
      throw new IllegalArgumentException("O nível de segurança não pode ser negativo!");
    }
    if (dataDeteccao == null) {
      throw new IllegalArgumentException("A data de deteção não pode ser nula!");
    }
    if (indicePerigo < 0.0) {
      throw new IllegalArgumentException("O índice de perigo não pode ser negativo!");
    }

    super(id, nome);
    this.tipoZona = tipoZona;
    this.nivelSeguranca = nivelSeguranca;
    this.indicePerigo = indicePerigo;
    this.dataDeteccao = dataDeteccao;

    this.robos = new ArrayList<>();
    this.eventos = new ArrayList<>();
    this.artefactos = new ArrayList<>();
  }


  /**
   * Verifica se a sala apresenta risco elevado para os robôs.
   * @return {@code true} se o índice de perigo for superior a 50.0;
   *         {@code false} caso contrário
   */
  public boolean ePerigosa() {
    return this.indicePerigo > 50.00;
  }

  //GESTÃO DAS LISTAS

  // Robôs
  /**
   * Adiciona um robô à sala, se não for nulo e ainda não estiver presente.
   * @param r robô a adicionar
   */
  public void adicionarRobo(Robo r) {
    if (r != null && !this.robos.contains(r)) {
      this.robos.add(r);
    }
  }

  /**
   * Remove um robô da sala.
   * @param r robô a remover
   */
  public void removerRobo(Robo r) {
    this.robos.remove(r);
  }

  /**
   * Verifica se um robô está associado a esta sala.
   * @param r robô a procurar
   * @return {@code true} se o robô não for nulo e estiver na sala;
   *         {@code false} caso contrário
   */
  public boolean contemRobo(Robo r) {
    if (r == null) {
      return false;
    }
    return this.robos.contains(r);
  }

  // Artefactos
  /**
   * Adiciona um artefacto à sala, se não for nulo e ainda não estiver presente.
   * @param a artefacto a adicionar
   */
  public void adicionarArtefacto(Artefacto a) {
    if (a != null && !this.artefactos.contains(a)) {
      this.artefactos.add(a);
    }
  }

  /**
   * Remove um artefacto da sala.
   * @param a artefacto a remover
   */
  public void removerArtefacto(Artefacto a) {
    this.artefactos.remove(a);
  }


  // Registos de Eventos (Um registo histórico é para manter logo nao faz sentido remover eventos)
  /**
   * Adiciona um registo de evento ao histórico da sala, se não for nulo.
   * @param evento registo de evento a adicionar
   */
  public void adicionarEvento(RegistoEvento evento) {
    if (evento != null) {
      this.eventos.add(evento);
    }
  }

  //GETTERS E SETTERS

  /**
   * Obtém o tipo de zona da sala.
   * @return tipo de zona
   */
  public TipoZona getTipoZona() {
    return tipoZona;
  }

  /**
   * Altera o tipo de zona da sala.
   * @param tipoZona novo tipo de zona
   * @throws IllegalArgumentException se o tipo de zona for nulo
   */
  public void setTipoZona(TipoZona tipoZona) {
    if (tipoZona == null) {
      throw new IllegalArgumentException("O tipo de Zona tem de ser definido!");
    }
    this.tipoZona = tipoZona;
  }

  /**
   * Obtém o nível de segurança da sala.
   * @return nível de segurança
   */
  public int getNivelSeguranca() {
    return nivelSeguranca;
  }

  /**
   * Altera o nível de segurança da sala.
   * @param nivelSeguranca novo nível de segurança
   * @throws IllegalArgumentException se o nível de segurança for negativo
   */
  public void setNivelSeguranca(int nivelSeguranca) {
    if (nivelSeguranca < 0) {
      throw new IllegalArgumentException("O nível de segurança não pode ser negativo!");
    }
    this.nivelSeguranca = nivelSeguranca;
  }

  /**
   * Obtém o índice de perigo da sala.
   * @return índice de perigo
   */
  public double getIndicePerigo() {
    return indicePerigo;
  }

  /**
   * Altera o índice de perigo da sala.
   * @param indicePerigo novo índice de perigo
   * @throws IllegalArgumentException se o índice de perigo for negativo
   */
  public void setIndicePerigo(double indicePerigo) {
    if (indicePerigo < 0.0) {
      throw new IllegalArgumentException("O índice de perigo não pode ser negativo!");
    }
    this.indicePerigo = indicePerigo;
  }

  /**
   * Obtém a data de deteção da sala.
   * @return data de deteção
   */
  public LocalDate getDataDeteccao() {
    return dataDeteccao;
  }

  /**
   * Altera a data de deteção da sala.
   * @param dataDeteccao nova data de deteção
   * @throws IllegalArgumentException se a data de deteção for nula
   */
  public void setDataDeteccao(LocalDate dataDeteccao) {
    if (dataDeteccao == null) {
      throw new IllegalArgumentException("A data de deteção não pode ser nula!");
    }
    this.dataDeteccao = dataDeteccao;
  }

  /**
   * Obtém uma cópia da lista de robôs associados à sala.
   * @return cópia da lista de robôs
   */
  public List<Robo> getRobos() {
    return new ArrayList<>(this.robos);
  }

  /**
   * Obtém uma cópia do histórico de eventos da sala.
   * @return cópia da lista de registos de eventos
   */
  public List<RegistoEvento> getEventos() {
    return new ArrayList<>(this.eventos);
  }

  /**
   * Obtém uma cópia da lista de artefactos associados à sala.
   * @return cópia da lista de artefactos
   */
  public List<Artefacto> getArtefactos() {
    return new ArrayList<>(this.artefactos);
  }

  //TOSTRING

  /**
   * Devolve uma representação textual da sala.
   * @return representação textual com os dados principais da sala
   */
  @Override
  public String toString() {
    return getClass().getSimpleName() + "[id=" + this.getId() + ", nome=" + this.getNome() + "]";
  }

}