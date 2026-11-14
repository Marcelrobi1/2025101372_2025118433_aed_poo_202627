package edu.ufp.inf.projlabyrinth.labirinto;

import edu.ufp.inf.projlabyrinth.artefacto.Artefacto;
import edu.ufp.inf.projlabyrinth.registo.RegistoEvento;
import edu.ufp.inf.projlabyrinth.robo.Robo;

import java.util.List;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Representa uma sala do labirinto e gere os robôs, artefactos, estações de
 * manutenção e registos de eventos associados.
 */
public class Sala {

  private String id;

  private String codigo;

  private TipoZona tipoZona;

  private int nivelSeguranca;

  private double indicePerigo;

  private LocalDate dataDeteccao;

  private List<Robo> robos;

  private List<RegistoEvento> eventos;

  private List<Artefacto> artefactos;

  private List<EstacaoManutencao> estacoes;

  /**
   * Cria uma sala e inicializa as suas listas de gestão.
   * @param id identificador da sala, que não pode ser nulo nem vazio
   * @param codigo código da sala, que não pode ser nulo nem vazio
   * @param tipoZona tipo ou categoria da zona, que não pode ser nulo
   * @param nivelSeguranca nível de segurança, que não pode ser negativo
   * @param indicePerigo índice de perigo, que não pode ser negativo
   * @param dataDeteccao data de deteção da sala, que não pode ser nula
   * @throws IllegalArgumentException se algum dos dados obrigatórios for inválido
   */
  public Sala(String id, String codigo, TipoZona tipoZona, int nivelSeguranca, double indicePerigo, LocalDate dataDeteccao) {

    // Validações
    if (id == null || id.trim().isEmpty()) {
      throw new IllegalArgumentException("O ID da sala não pode ser nulo!");
    }
    if (codigo == null || codigo.trim().isEmpty()) {
      throw new IllegalArgumentException("O código da sala não pode ser nulo!");
    }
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

    this.id = id;
    this.codigo = codigo;
    this.tipoZona = tipoZona;
    this.nivelSeguranca = nivelSeguranca;
    this.indicePerigo = indicePerigo;
    this.dataDeteccao = dataDeteccao;

    this.robos = new ArrayList<>();
    this.eventos = new ArrayList<>();
    this.artefactos = new ArrayList<>();
    this.estacoes = new ArrayList<>();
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

  // Estações de Manutenção
  /**
   * Adiciona uma estação de manutenção à sala, se não for nula e ainda não
   * estiver presente.
   * @param e estação de manutenção a adicionar
   */
  public void adicionarEstacao(EstacaoManutencao e) {
    if (e != null && !this.estacoes.contains(e)) {
      this.estacoes.add(e);
    }
  }

  /**
   * Remove uma estação de manutenção da sala.
   * @param e estação de manutenção a remover
   */
  public void removerEstacao(EstacaoManutencao e) {
    this.estacoes.remove(e);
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
   * Obtém o identificador da sala.
   * @return identificador da sala
   */
  public String getId() {
    return id;
  }

  /**
   * Obtém o código da sala.
   * @return código da sala
   */
  public String getCodigo() {
    return codigo;
  }

  /**
   * Altera o código da sala.
   * @param codigo novo código da sala
   */
  public void setCodigo(String codigo) {
    this.codigo = codigo;
  }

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
   */
  public void setTipoZona(TipoZona tipoZona) {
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
   */
  public void setNivelSeguranca(int nivelSeguranca) {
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
   */
  public void setIndicePerigo(double indicePerigo) {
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
   */
  public void setDataDeteccao(LocalDate dataDeteccao) {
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

  /**
   * Obtém uma cópia da lista de estações de manutenção associadas à sala.
   * @return cópia da lista de estações de manutenção
   */
  public List<EstacaoManutencao> getEstacoes() {
    return new ArrayList<>(this.estacoes);
  }

  // EQUALS, HASHCODE & TOSTRING

  /**
   * Compara esta sala com outro objeto.
   * Duas salas são iguais quando têm o mesmo identificador e pertencem
   * à mesma classe.
   * @param o objeto a comparar com esta sala
   * @return {@code true} se os objetos forem iguais; {@code false} caso contrário
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Sala sala = (Sala) o;
    // Duas salas são iguais se tiverem exatamente o mesmo ID
    return id.equals(sala.id);
  }

  /**
   * Devolve o código hash da sala, calculado a partir do identificador.
   * @return código hash da sala
   */
  @Override
  public int hashCode() {
    // Gera um código numérico baseado no ID da sala
    return id.hashCode();
  }

  /**
   * Devolve uma representação textual da sala.
   * @return representação textual com os dados principais da sala
   */
  @Override
  public String toString() {
    return "Sala{" +
            "id='" + id + '\'' +
            ", codigo='" + codigo + '\'' +
            ", tipoZona=" + tipoZona +
            ", nivelSeguranca=" + nivelSeguranca +
            ", indicePerigo=" + indicePerigo +
            ", dataDeteccao=" + dataDeteccao +
            '}';
  }

}