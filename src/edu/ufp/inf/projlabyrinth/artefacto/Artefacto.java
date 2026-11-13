package edu.ufp.inf.projlabyrinth.artefacto;

import java.time.LocalDateTime;
import java.util.Objects;

public abstract class Artefacto {


  private String id;

  private String descricao;

  private double peso;

  private double valorCientifico;

  private int impactoOperacional;

  private LocalDateTime dataDescoberta;

  public Artefacto(String id, String descricao, double peso, double valorCientifico, int impactoOperacional, LocalDateTime dataDescoberta) {
    if (id == null || id.isBlank()) {
      throw new IllegalArgumentException("O id não pode ser vazio");
    }
    if (peso < 0) {
      throw new IllegalArgumentException("Peso não podem ser negativos");
    }
    if (valorCientifico < 0) {
      throw new IllegalArgumentException("Valor cientifico Nao pode ser negativo");
    }
    this.id = id;
    this.descricao = descricao;
    this.peso = peso;
    this.valorCientifico = valorCientifico;
    this.impactoOperacional = impactoOperacional;
    this.dataDescoberta = dataDescoberta;
  }

  //GETTER
  public String getId() {
    return id;
  }

  public String getDescricao() {
    return descricao;
  }

  public double getPeso() { return peso;}

  public double getValorCientifico() {
    return valorCientifico;
  }

  public int getImpactoOperacional() {
    return impactoOperacional;
  }

  public LocalDateTime getDataDescoberta() {
    return dataDescoberta;
  }

  //SETTERS


  public void setDescricao(String descricao) {
    this.descricao = descricao;
  }

  public void setPeso(double peso) {
    this.peso = peso;
  }

  public void setValorCientifico(double valorCientifico) {
    this.valorCientifico = valorCientifico;
  }

  public void setImpactoOperacional(int impactoOperacional) {
    this.impactoOperacional = impactoOperacional;
  }

  //toString
  @Override
  public String toString() {
    return descrever();
  }
  //Equals e Hashcode
  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    Artefacto artefacto = (Artefacto) o;
    return Objects.equals(id, artefacto.id);
  }

  @Override
  public int hashCode() {
    return id.hashCode();
  }



  public abstract double calcularRisco();

  public abstract String descrever();

}