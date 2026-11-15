package edu.ufp.inf.projlabyrinth.labirinto;

import edu.ufp.inf.projlabyrinth.robo.EstadoRobo;
import edu.ufp.inf.projlabyrinth.robo.Robo;

import java.util.List;
import java.util.Objects;

/**
 * Representa uma estação de manutenção associada a uma sala do labirinto.
 * Guarda a informação sobre os serviços disponibilizados, a capacidade e o
 */
public class EstacaoManutencao {

  private final String id;

  private String nome;

  private TipoServico tipoServico;

  private Sala sala;

  /**
   * Cria uma estação de manutenção com os dados indicados.
   *
   * @param id identificador da estação, que não pode ser nulo nem vazio
   * @param nome nome da estação, que não pode ser nulo nem vazio
   * @param tipoServico tipo de serviço, que não pode ser nulo
   * @param sala sala à qual a estação está associada, que não pode ser nula
   * @throws IllegalArgumentException se algum dos dados obrigatórios for inválido
   */
  public EstacaoManutencao(String id, String nome, TipoServico tipoServico, Sala sala) {

    // Validações
    if (id == null || id.isBlank()) {
      throw new IllegalArgumentException("O ID da estação de manutenção não pode ser nulo!");
    }

    if (nome == null || nome.isBlank()) {
      throw new IllegalArgumentException("O nome da estação não pode ser nulo!");
    }

    if (tipoServico == null) {
      throw new IllegalArgumentException("O tipo de serviço não pode ser nulo!");
    }

    if (sala == null) {
      throw new IllegalArgumentException("A estação de manutenção tem de estar associada a uma sala válida!");
    }



    this.id = id;
    this.nome = nome;
    this.tipoServico = tipoServico;
    this.sala = sala;
    sala.adicionarEstacao(this);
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
  public TipoServico getTipoServico() {
    return tipoServico;
  }

  /**
   * Obtém a sala à qual a estação está associada.
   * @return sala associada à estação
   */
  public Sala getSala() {
    return sala;
  }

  /**Atribui o nome
   * @param nome não pode ser null nem vazio*/
  public void setNome(String nome) {
    if (nome == null || nome.isBlank()) {
      throw new IllegalArgumentException("O nome da estação não pode ser nulo!");
    }
    this.nome = nome;
  }

  /**Atribui o Tipo de serviço
   * @param tipoServico não pode ser null*/
  public void setTipoServico(TipoServico tipoServico) {
    if (tipoServico == null) {
      throw new IllegalArgumentException("O tipo de serviço não pode ser nulo!");
    }
    this.tipoServico = tipoServico;
  }

  /**Atribui a sala
   * @param sala não pode ser null*/
  public void setSala(Sala sala) {
    if (sala == null) {
      throw new IllegalArgumentException("A estação de manutenção tem de estar associada a uma sala válida!");
    }
    this.sala = sala;
    sala.adicionarEstacao(this);
  }

  /**
   * Realiza o atendimento completo de um robô na estação de manutenção.
   * Verifica se o robô está na mesma sala, repara robôs avariados e recarrega
   * a bateria até 100%.
   * @param r robô a atender, que não pode ser nulo
   * @throws IllegalArgumentException se o robô for nulo
   * @throws IllegalStateException se o robô não estiver na sala da estação ou estiver inativo
   */
  public boolean atender(Robo r) {

    if (r == null) {
      throw new IllegalArgumentException("O robô não pode ser nulo!");
    }
    if (!this.sala.contemRobo(r)) {
      throw new IllegalStateException("O robô não está na sala da estação de manutenção!");
    }
    if (r.getEstado() == EstadoRobo.INATIVO) {
      throw new IllegalStateException("O robô está inativo e não pode ser atendido!");
    }
    boolean atendido = false;

    // Reparação
    if (r.getEstado() == EstadoRobo.AVARIADO && tipoServico.equals(TipoServico.REPARACAO)) {
      r.setEstado(EstadoRobo.ATIVO);
      atendido = true;
    }

    // Recarregamento
    if (r.getBateria() < 100.0 && tipoServico.equals(TipoServico.CARGA)) {
      r.setBateria(100.0);
      atendido = true;
    }
    r.adicionarEstacao(this);
    return atendido;
  }

  // EQUALS, HASHCODE & TOSTRING

  /**
   * Compara esta estação com outro objeto.
   * Duas estações são iguais quando têm o mesmo identificador.
   * @param o objeto a comparar com esta estação
   * @return {@code true} se os objetos forem iguais; {@code false} caso contrário
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    EstacaoManutencao that = (EstacaoManutencao) o;
    return Objects.equals(id, that.id);
  }

  /**
   * Devolve o código hash da estação, calculado a partir do identificador.
   * @return código hash da estação
   */
  @Override
  public int hashCode() {
    return Objects.hash(id);
  }

  /**
   * Devolve uma representação textual da estação.
   * @return representação textual com o identificador, nome, tipo de serviço e identificador da sala associada
   */
  @Override
  public String toString() {
    return "EstacaoManutencao{" +
            "id='" + id + '\'' +
            ", nome='" + nome + '\'' +
            ", tipoServico='" + tipoServico + '\'' +
            ", sala=" + (sala != null ? sala.getId() : null) +
            '}';
  }
}
