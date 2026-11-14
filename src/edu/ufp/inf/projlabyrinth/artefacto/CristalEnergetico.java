package edu.ufp.inf.projlabyrinth.artefacto;

import java.time.LocalDateTime;

/**Clase Cristal Energetico
 * filha de Artefacto
 * Atributos unicos: EnergiaArmazenada e Estabilidade
 * Metodos para asignar e obter atributos unicos
 * Metodo para calcular risco
 * */
public class CristalEnergetico extends Artefacto {

  private double energiaArmazenada;

  private int estabilidade;

  /**Construtor do Cristal Energetico
   * Valida que a anergia armazenaa asignada sejan um valor positivos
   * Valida se a estabilidade esta entre 0-10*/
  public CristalEnergetico(String id, String descricao, double peso, double valorCientifico, int impactoOperacional, LocalDateTime dataDescoberta, double energiaArmazenada, int estabilidade) {

    super(id, descricao, peso, valorCientifico, impactoOperacional, dataDescoberta);
    if (estabilidade < 0 || estabilidade > 10) {
      throw new IllegalArgumentException("O estabilidade deve ser maior que zero");
    }
    if (energiaArmazenada < 0) {
      throw new IllegalArgumentException("A energia armazenada nao pode ser negativa");
    }
    this.energiaArmazenada = energiaArmazenada;
    this.estabilidade = estabilidade;
  }
  //GETTERS

  /**Obter Energia armazenada*/
  public double getEnergiaArmazenada() {
    return energiaArmazenada;
  }

  /**Obter Estabilidade*/
  public int getEstabilidade() {
    return estabilidade;
  }

  //SETTERS

  /**Adicionar energia armazenada*/
  public void setEnergiaArmazenada(double energiaArmazenada) {
    this.energiaArmazenada = energiaArmazenada;
  }

  /**Adicionar estabilidade
   * Verifica que a estabilidade não for inferior a zero nem superior a dez*/
  public void setEstabilidade(int estabilidade) {
    if (estabilidade < 0 || estabilidade > 10) {
      throw new IllegalArgumentException("O estabilidade deve ser entre 0 e 10");
    }
    this.estabilidade = estabilidade;
  }
  /**Risco é a relação entre a energia armazenada e a estabilidade mais 1 */
  public double calcularRisco() {
  return energiaArmazenada / (estabilidade + 1);
  }
  /**Metodo para obter a descrição unica do cristal energético*/
  public String descrever() {
    return "Cristal " + getId() + " (" + getDescricao() + ") | energia = " +  energiaArmazenada + "| Peso= " + getPeso() + " | Risco= " + calcularRisco();
  }



}