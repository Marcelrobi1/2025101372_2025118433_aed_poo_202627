package edu.ufp.inf.projlabyrinth.artefacto;

import java.time.LocalDateTime;
import java.util.Objects;

/**Clase abstrata Artefacto
 * Atributos gerais dos artefactos
 * Construtor
 * Metodos gerais de cada artefactos*/

public abstract class Artefacto {


  private String id;

  private String descricao;

  private double peso;

  private double valorCientifico;

  private int impactoOperacional;

  private LocalDateTime dataDescoberta;

  /**Construtor da Clase abstrata artefactos
   * Não aceita id nulo ou vazio
   * Não aceita peso inferior ou igual a zero
   * O valor cientifico não pode ser inferior ou igual a zero*/
  public Artefacto(String id, String descricao, double peso, double valorCientifico, int impactoOperacional, LocalDateTime dataDescoberta) {
    if (id == null || id.isBlank()) {
      throw new IllegalArgumentException("O id não pode ser vazio");
    }
    if (peso <= 0) {
      throw new IllegalArgumentException("Peso não pode ser inferior ou igual a 0");
    }
    if (valorCientifico <= 0) {
      throw new IllegalArgumentException("Valor cientifico não pode ser inferior ou igual a 0");
    }
    this.id = id;
    this.descricao = descricao;
    this.peso = peso;
    this.valorCientifico = valorCientifico;
    this.impactoOperacional = impactoOperacional;
    this.dataDescoberta = dataDescoberta;
  }

  //GETTERS

  /**Obter Id do artefacto*/
  public String getId() {
    return id;
  }
  /**Obter descrição do artefacto*/
  public String getDescricao() {
    return descricao;
  }
  /**Obter Peso do artefacto*/
  public double getPeso() { return peso;}

  /**Obter Valor cientifico do artefacto*/
  public double getValorCientifico() {
    return valorCientifico;
  }

  /**Obter Impacto Operacional do artefacto*/
  public int getImpactoOperacional() {
    return impactoOperacional;
  }
  /**Obter Data de descoberta do artefacto*/
  public LocalDateTime getDataDescoberta() {
    return dataDescoberta;
  }

  //SETTERS

  /**Adicionar descrição*/
  public void setDescricao(String descricao) {
    this.descricao = descricao;
  }
  /**Adicionar peso*/
  public void setPeso(double peso) {
    this.peso = peso;
  }

  /**Adicionar valor cientifico*/
  public void setValorCientifico(double valorCientifico) {
    this.valorCientifico = valorCientifico;
  }

  /**Adicionar impacto opracional*/
  public void setImpactoOperacional(int impactoOperacional) {
    this.impactoOperacional = impactoOperacional;
  }

  //toString
  /**Função toString imprime a descrição de cada tipo de artefacto*/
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


  /**Função astrata, cada artefacto tem um tipo de risco diferente*/
  public abstract double calcularRisco();
  /**Função astrata, cada artefacto tem uma descrição unica*/
  public abstract String descrever();

}