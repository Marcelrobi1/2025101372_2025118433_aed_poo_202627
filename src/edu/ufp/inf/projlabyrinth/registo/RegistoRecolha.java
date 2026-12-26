package edu.ufp.inf.projlabyrinth.registo;

import java.time.LocalDateTime;

/**
 * Regista a recolha de um artefacto por um robô numa sala.
 * Guarda o identificador do artefacto, o seu peso e o valor científico.
 */
public class RegistoRecolha extends RegistoEvento {

  private int artefactoId;

  private double pesoRecolhido;

  private double valorCientifico;

  /**
   * Cria um registo de recolha com a data e hora atuais.
   * @param id identificador do registo
   * @param timestamp data e hora da recolha
   * @param artefactoId identificador do artefacto recolhido, que não pode ser negativo
   * @param pesoRecolhido peso do artefacto, que não pode ser negativo
   * @param valorCientifico valor científico do artefacto, que não pode ser negativo
   * @param robotId identificador do robô que efetuou a recolha
   * @param salaId identificador da sala onde ocorreu a recolha
   * @throws IllegalArgumentException se o identificador do artefacto for negativo,
   *                                  ou se o peso ou valor científico forem negativos
   */
  public RegistoRecolha(int id, LocalDateTime timestamp, int robotId, int salaId, int artefactoId, double pesoRecolhido, double valorCientifico) {

    super(id, timestamp, robotId, salaId);

    if (artefactoId < 0) {
      throw new IllegalArgumentException("O ID do artefacto não pode ser negativo!");
    }
    if (pesoRecolhido < 0.0) {
      throw new IllegalArgumentException("O peso recolhido não pode ser negativo!");
    }
    if (valorCientifico < 0.0) {
      throw new IllegalArgumentException("O valor científico não pode ser negativo!");
    }


    this.artefactoId = artefactoId;
    this.pesoRecolhido = pesoRecolhido;
    this.valorCientifico = valorCientifico;
  }


  /**
   * Obtém o identificador do artefacto recolhido.
   * @return identificador do artefacto
   */
  public int getArtefactoId() {
    return artefactoId;
  }

  /**
   * Obtém o peso do artefacto recolhido.
   * @return peso recolhido
   */
  public double getPesoRecolhido() {
    return pesoRecolhido;
  }

  /**
   * Altera o peso do artefacto recolhido.
   * @param pesoRecolhido novo peso recolhido
   */
  public void setPesoRecolhido(double pesoRecolhido) {
    if (pesoRecolhido < 0.0) {
      throw new IllegalArgumentException("O peso recolhido não pode ser negativo!");
    }
    this.pesoRecolhido = pesoRecolhido;
  }

  /**
   * Obtém o valor científico do artefacto recolhido.
   * @return valor científico
   */
  public double getValorCientifico() {
    return valorCientifico;
  }

  /**
   * Altera o valor científico do artefacto recolhido.
   * @param valorCientifico novo valor científico
   */
  public void setValorCientifico(double valorCientifico) {
    if (valorCientifico < 0.0) {
      throw new IllegalArgumentException("O valor científico não pode ser negativo!");
    }
    this.valorCientifico = valorCientifico;
  }


  /**
   * Produz uma descrição textual da recolha, incluindo o instante, o robô,
   * o artefacto, a sala, o peso e o valor científico.
   * @return descrição do evento de recolha
   */
  @Override
  public String descrever() {
    return "[" + getTimestamp() + "] Recolha: O Robô '" + getRobotId() +
            "' recolheu o '" + artefactoId + "' na sala '" + getSalaId() +
            "' (Peso: " + pesoRecolhido + " kg | Valor: " + valorCientifico + ").";
  }

}