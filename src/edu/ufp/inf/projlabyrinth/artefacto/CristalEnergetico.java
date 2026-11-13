package edu.ufp.inf.projlabyrinth.artefacto;

import java.time.LocalDateTime;

public class CristalEnergetico extends Artefacto {

  private double energiaArmazenada;

  private int estabilidade;

  public CristalEnergetico(String id, String descricao, double peso, double valorCientifico, int impactoOperacional, LocalDateTime dataDescoberta, double energiaArmazenada, int estabilidade) {

    super(id, descricao, peso, valorCientifico, impactoOperacional, dataDescoberta);
    this.energiaArmazenada = energiaArmazenada;
    this.estabilidade = estabilidade;
  }
  //GETTERS
  public double getEnergiaArmazenada() {
    return energiaArmazenada;
  }

  public int getEstabilidade() {
    return estabilidade;
  }

  //SETTERS

  public void setEnergiaArmazenada(double energiaArmazenada) {
    this.energiaArmazenada = energiaArmazenada;
  }

  public void setEstabilidade(int estabilidade) {
    if (estabilidade < 0 || estabilidade > 10) {
      throw new IllegalArgumentException("O estabilidade deve ser entre 0 e 10");
    }
    this.estabilidade = estabilidade;
  }

  public double calcularRisco() {
  return energiaArmazenada / (estabilidade + 1);
  }

  public String descrever() {
    return "Cristal " + getId() + " (" + getDescricao() + ") | energia = " +  energiaArmazenada + "| Peso= " + getPeso() + " | Risco= " + calcularRisco();
  }



}