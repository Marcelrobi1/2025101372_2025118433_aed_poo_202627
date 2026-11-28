package edu.ufp.inf.projlabyrinth.entidades;

import java.time.LocalDateTime;

/**
 * Clase Cristal Energetico
 * filha de Artefacto
 * Atributos unicos: EnergiaArmazenada e Estabilidade
 * Metodos para asignar e obter atributos unicos
 * Metodo para calcular risco
 */
public class CristalEnergetico extends Artefacto {

  private double energiaArmazenada;

  private int estabilidade;

  /**
   * Construtor do Cristal Energetico
   * Valida que a anergia armazenaa asignada sejan um valor positivos
   * Valida se a estabilidade esta entre 0-10 @param id the id
   *
   * @param descricao          a descricao
   * @param peso               o peso
   * @param valorCientifico    o valor cientifico
   * @param impactoOperacional o impacto operacional
   * @param dataDescoberta     a data descoberta
   * @param energiaArmazenada  a energia armazenada
   * @param estabilidade       a estabilidade
   */
  public CristalEnergetico(int id, String descricao, double peso, double valorCientifico, int impactoOperacional, LocalDateTime dataDescoberta, double energiaArmazenada, int estabilidade) {
    if (estabilidade < 0 || estabilidade > 10) {
      throw new IllegalArgumentException("O estabilidade deve ser maior que zero");
    }
    if (energiaArmazenada < 0) {
      throw new IllegalArgumentException("A energia armazenada nao pode ser negativa");
    }

    super(id, descricao, peso, valorCientifico, impactoOperacional, dataDescoberta);

    this.energiaArmazenada = energiaArmazenada;
    this.estabilidade = estabilidade;
  }
  //GETTERS

  /**
   * Obter Energia armazenada
   * @return  a energia armazenada
   */
  public double getEnergiaArmazenada() {
    return energiaArmazenada;
  }

  /**
   * Obter Estabilidade
   * @return  a estabilidade
   */
  public int getEstabilidade() {
    return estabilidade;
  }

  //SETTERS

  /**
   * Adicionar energia armazenada
   * @param energiaArmazenada a energia armazenada
   */
  public void setEnergiaArmazenada(double energiaArmazenada) {
    this.energiaArmazenada = energiaArmazenada;
  }

  /**
   * Adicionar estabilidade
   * Verifica que a estabilidade não for inferior a zero nem superior a dez
   * @param estabilidade a estabilidade
   */
  public void setEstabilidade(int estabilidade) {
    if (estabilidade < 0 || estabilidade > 10) {
      throw new IllegalArgumentException("O estabilidade deve ser entre 0 e 10");
    }
    this.estabilidade = estabilidade;
  }

  /**Calcular Risco
   * Relação entre a energia armazenada e a estabilidade mais 1 */
  @Override
  public double calcularRisco() {
  return energiaArmazenada / (estabilidade + 1);
  }

  /**Metodo para obter a descrição do cristal energético*/
  @Override
  public String descrever() {
    return "Cristal " + getId() + " (" + getDescricao() + ") | energia = " +  energiaArmazenada + "| Peso= " + getPeso() + " | Risco= " + calcularRisco();
  }

}