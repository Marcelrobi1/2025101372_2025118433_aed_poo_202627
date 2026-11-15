package edu.ufp.inf.projlabyrinth.labirinto;

import edu.ufp.inf.projlabyrinth.robo.EstadoRobo;
import edu.ufp.inf.projlabyrinth.robo.Robo;

import java.util.Objects;

/**
 * Representa uma estação de manutenção associada a uma sala do labirinto.
 * Guarda o seu identificador, nome, tipo de serviço e sala associada.
 */
public class EstacaoManutencao {

  private String id;

  private String nome;

  private String tipoServico;

  private Sala sala;

  /**
   * Cria uma estação de manutenção com os dados indicados.
   *
   * @param id identificador da estação, que não pode ser nulo nem vazio
   * @param nome nome da estação, que não pode ser nulo nem vazio
   * @param tipoServico tipo de serviço, que não pode ser nulo nem vazio
   * @param sala sala à qual a estação está associada, que não pode ser nula
   * @throws IllegalArgumentException se algum dos dados obrigatórios for inválido
   */
  public EstacaoManutencao(String id, String nome, String tipoServico, Sala sala) {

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

    if (sala == null) {
      throw new IllegalArgumentException("A estação de manutenção tem de estar associada a uma sala válida!");
    }

    this.id = id;
    this.nome = nome;
    this.tipoServico = tipoServico;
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
   * Altera o identificador da estação.
   * @param id novo identificador da estação
   */
  public void setId(String id) {
    this.id = id;
  }

  /**
   * Obtém o nome da estação.
   * @return nome da estação
   */
  public String getNome() {
    return nome;
  }

  /**
   * Altera o nome da estação.
   * @param nome novo nome da estação
   */
  public void setNome(String nome) {
    this.nome = nome;
  }

  /**
   * Obtém o tipo de serviço disponibilizado pela estação.
   * @return tipo de serviço
   */
  public String getTipoServico() {
    return tipoServico;
  }

  /**
   * Altera o tipo de serviço disponibilizado pela estação.
   * @param tipoServico novo tipo de serviço
   */
  public void setTipoServico(String tipoServico) {
    this.tipoServico = tipoServico;
  }

  /**
   * Obtém a sala à qual a estação está associada.
   * @return sala associada à estação
   */
  public Sala getSala() {
    return sala;
  }

  /**
   * Altera a sala associada à estação.
   * @param sala nova sala associada
   */
  public void setSala(Sala sala) {
    this.sala = sala;
  }

  /**
   * Realiza o atendimento completo de um robô na estação de manutenção.
   * Verifica se o robô está na mesma sala, repara robôs avariados e recarrega
   * a bateria até 100%. Regista também a estação no histórico do robô.
   * @param r robô a atender, que não pode ser nulo
   * @throws IllegalArgumentException se o robô for nulo
   * @throws IllegalStateException se o robô não estiver na sala da estação ou estiver inativo
   */
  public void atender(Robo r) {

    if (r == null) {
      throw new IllegalArgumentException("O robô não pode ser nulo!");
    }

    if (!this.sala.contemRobo(r)) {
      throw new IllegalStateException("O robô não está na sala da estação de manutenção!");
    }

    if (r.getEstado() == EstadoRobo.INATIVO) {
      throw new IllegalStateException("O robô está inativo e não pode ser atendido!");
    }

    boolean acaoRealizada = false;

    // Reparação
    if (r.getEstado() == EstadoRobo.AVARIADO) {
      r.setEstado(EstadoRobo.ATIVO);
      acaoRealizada = true;
      System.out.println("O robô [" + r.getNome() + "] foi reparado com sucesso!");
    }

    // Recarregamento
    if (r.getBateria() < 100.0) {
      r.setBateria(100.0);
      acaoRealizada = true;
      System.out.println("Bateria do robô [" + r.getNome() + "] recarregada a 100%.");
    }

    if (!acaoRealizada) {
      System.out.println("O robô [" + r.getNome() + "] já se encontra operacional e com carga máxima.");
    }

    // Registo
    if (!r.getEstacoes().contains(this)) {
      r.adicionarEstacao(this);
    }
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
