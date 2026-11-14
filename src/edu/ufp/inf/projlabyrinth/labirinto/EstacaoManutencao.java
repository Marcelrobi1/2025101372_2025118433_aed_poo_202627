package edu.ufp.inf.projlabyrinth.labirinto;

import edu.ufp.inf.projlabyrinth.robo.Robo;

/**
 * Representa uma estação de manutenção associada a uma sala do labirinto.
 * Guarda a informação sobre os serviços disponibilizados, a capacidade e o
 * custo de recarga.
 */
public class EstacaoManutencao {

  private String id;

  private String nome;

  private String tipoServico;

  private int capacidade;

  private double custoRecarga;

  private Sala sala;

  /**
   * Cria uma estação de manutenção com os dados indicados.
   *
   * @param id identificador da estação, que não pode ser nulo
   * @param nome nome da estação, que não pode ser nulo
   * @param tipoServico tipo de serviço, que não pode ser nulo
   * @param capacidade capacidade da estação, que não pode ser negativa
   * @param custoRecarga custo de recarga, que não pode ser negativo
   * @param sala sala à qual a estação está associada
   * @throws IllegalArgumentException se algum dos dados não respeitar as validações
   */

  public EstacaoManutencao(String id, String nome, String tipoServico, int capacidade, double custoRecarga, Sala sala) {

    // Validações
    if (id == null || id.trim().isEmpty()) {
      throw new IllegalArgumentException("O ID da estação de manutenção não pode ser nulo!");
    }

    if (nome == null || nome.trim().isEmpty()) {
      throw new IllegalArgumentException("O nome da estação não pode ser nulo!");
    }

    if (tipoServico == null || tipoServico.trim().isEmpty()) {
      throw new IllegalArgumentException("O tipo de serviço não pode ser nulo!");
    }

    if (capacidade < 0) {
      throw new IllegalArgumentException("A capacidade da estação não pode ser negativa!");
    }

    if (custoRecarga < 0.0) {
      throw new IllegalArgumentException("O custo de recarga não pode ser negativo!");
    }

    if (sala == null) {
      throw new IllegalArgumentException("A estação de manutenção tem de estar associada a uma sala válida!");
    }

    this.id = id;
    this.nome = nome;
    this.tipoServico = tipoServico;
    this.capacidade = capacidade;
    this.custoRecarga = custoRecarga;
    this.sala = sala;
  }

  /**
   * Obtém o identificador da estação.
   * @return identificador da estação
   */
  public String getId() {
    return id;
  }

  /**
   * Obtém o nome da estação.
   * @return nome da estação
   */
  public String getNome() {
    return nome;
  }

  /**
   * Obtém o tipo de serviço disponibilizado pela estação.
   * @return tipo de serviço
   */
  public String getTipoServico() {
    return tipoServico;
  }

  /**
   * Obtém a capacidade da estação.
   * @return capacidade da estação
   */
  public int getCapacidade() {
    return capacidade;
  }

  /**
   * Obtém o custo de recarga da estação.
   * @return custo de recarga
   */
  public double getCustoRecarga() {
    return custoRecarga;
  }

  /**
   * Obtém a sala à qual a estação está associada.
   * @return sala associada à estação
   */
  public Sala getSala() {
    return sala;
  }

  /**
   * Atende o robô indicado.
   * <p>Este método ainda não executa operações de atendimento.</p>
   * @param r robô a atender
   */
  public void atender(Robo r) {
  }

  // EQUALS, HASHCODE & TOSTRING

  /**
   * Compara esta estação com outro objeto.
   * Duas estações são consideradas iguais quando têm o mesmo identificador.
   * @param o objeto a comparar com esta estação
   * @return {@code true} se os objetos forem iguais; {@code false} caso contrário
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    EstacaoManutencao that = (EstacaoManutencao) o;
    return id.equals(that.id);
  }

  /**
   * Devolve o código hash da estação, calculado a partir do identificador.
   * @return código hash da estação
   */
  @Override
  public int hashCode() {
    return id.hashCode();
  }

  /**
   * Devolve uma representação textual da estação.
   * @return representação textual com os dados da estação
   */
  @Override
  public String toString() {
    return "EstacaoManutencao{" +
            "id='" + id + '\'' +
            ", nome='" + nome + '\'' +
            ", tipoServico='" + tipoServico + '\'' +
            ", capacidade=" + capacidade +
            ", custoRecarga=" + custoRecarga +
            '}';
  }
}