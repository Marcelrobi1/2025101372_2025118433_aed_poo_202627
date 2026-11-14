package edu.ufp.inf.projlabyrinth.registo;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Representa a informação comum a um evento registado durante a exploração
 * do labirinto.
 * <p>Cada registo identifica o evento, o instante em que ocorreu, o robô
 * associado e a sala onde aconteceu.</p>
 */
public abstract class RegistoEvento {

  private String id;

  private LocalDateTime timestamp;

  private String robotId;

  private String salaId;

  /**
   * Cria um registo de evento com os dados indicados.
   * @param id identificador do registo, que não pode ser nulo nem vazio
   * @param timestamp data e hora do evento, que não podem ser nulas
   * @param robotId identificador do robô associado, que não pode ser nulo nem vazio
   * @param salaId identificador da sala onde ocorreu o evento, que não pode ser nulo nem vazio
   * @throws IllegalArgumentException se algum dos dados obrigatórios for inválido
   */
  public RegistoEvento(String id, LocalDateTime timestamp, String robotId, String salaId) {

    if (id == null || id.trim().isEmpty()) {
      throw new IllegalArgumentException("O ID do registo não pode ser nulo ou vazio!");
    }
    if (timestamp == null) {
      throw new IllegalArgumentException("O timestamp não pode ser nulo!");
    }
    if (robotId == null || robotId.trim().isEmpty()) {
      throw new IllegalArgumentException("O ID do robô não pode ser nulo ou vazio!");
    }
    if (salaId == null || salaId.trim().isEmpty()) {
      throw new IllegalArgumentException("O ID da sala não pode ser nulo ou vazio!");
    }

    this.id = id;
    this.timestamp = timestamp;
    this.robotId = robotId;
    this.salaId = salaId;
  }

  /**
   * Devolve uma descrição deste evento.
   * @return descrição do evento
   */
  public abstract String descrever();

  // GETTERS & SETTERS

  /**
   * Obtém o identificador deste registo.
   * @return identificador do registo
   */
  public String getId() {
    return id;
  }

  /**
   * Altera o identificador deste registo.
   * @param id novo identificador, que não pode ser nulo nem vazio
   * @throws IllegalArgumentException se o identificador for nulo ou vazio
   */
  public void setId(String id) {
    if (id == null || id.trim().isEmpty()) {
      throw new IllegalArgumentException("O ID não pode ser nulo ou vazio!");
    }
    this.id = id;
  }

  /**
   * Obtém a data e hora em que ocorreu o evento.
   * @return data e hora do evento
   */
  public LocalDateTime getTimestamp() {
    return timestamp;
  }

  /**
   * Altera a data e hora do evento.
   * @param timestamp nova data e hora, que não pode ser nula
   * @throws IllegalArgumentException se a data e hora forem nulas
   */
  public void setTimestamp(LocalDateTime timestamp) {
    if (timestamp == null) {
      throw new IllegalArgumentException("O timestamp não pode ser nulo!");
    }
    this.timestamp = timestamp;
  }

  /**
   * Obtém o identificador do robô associado ao evento.
   * @return identificador do robô
   */
  public String getRobotId() {
    return robotId;
  }

  /**
   * Altera o identificador do robô associado ao evento.
   * @param robotId novo identificador, que não pode ser nulo nem vazio
   * @throws IllegalArgumentException se o identificador for nulo ou vazio
   */
  public void setRobotId(String robotId) {
    if (robotId == null || robotId.trim().isEmpty()) {
      throw new IllegalArgumentException("O ID do robô não pode ser nulo ou vazio!");
    }
    this.robotId = robotId;
  }

  /**
   * Obtém o identificador da sala onde ocorreu o evento.
   * @return identificador da sala
   */
  public String getSalaId() {
    return salaId;
  }

  /**
   * Altera o identificador da sala onde ocorreu o evento.
   * @param salaId novo identificador, que não pode ser nulo nem vazio
   * @throws IllegalArgumentException se o identificador for nulo ou vazio
   */
  public void setSalaId(String salaId) {
    if (salaId == null || salaId.trim().isEmpty()) {
      throw new IllegalArgumentException("O ID da sala não pode ser nulo ou vazio!");
    }
    this.salaId = salaId;
  }

  /**
   * Compara este registo com outro objeto.
   * Dois registos são iguais quando têm o mesmo identificador e pertencem
   * à mesma classe.
   * @param o objeto a comparar com este registo
   * @return {@code true} se os objetos forem iguais; {@code false} caso contrário
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    RegistoEvento that = (RegistoEvento) o;
    return Objects.equals(id, that.id);
  }

  /**
   * Devolve o código hash deste registo, calculado a partir do identificador.
   * @return código hash do registo
   */
  @Override
  public int hashCode() {
    return Objects.hash(id);
  }

  /**
   * Devolve uma representação textual deste registo.
   * @return representação textual com o identificador, data e hora,
   *         identificador do robô e identificador da sala
   */
  @Override
  public String toString() {
    return "RegistoEvento{" +
            "id='" + id + '\'' +
            ", timestamp=" + timestamp +
            ", robotId='" + robotId + '\'' +
            ", salaId='" + salaId + '\'' +
            '}';
  }
}