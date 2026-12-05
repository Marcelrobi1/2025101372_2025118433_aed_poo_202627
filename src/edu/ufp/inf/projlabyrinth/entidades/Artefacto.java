package edu.ufp.inf.projlabyrinth.entidades;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Clase abstrata de Artefacto
 * Atributos gerais dos artefactos
 * Construtor
 * Metodos gerais de cada artefactos
 */
public abstract class Artefacto extends Entidade {


  private String descricao;

  private double peso;

  private double valorCientifico;

  private int impactoOperacional;

  private LocalDateTime dataDescoberta;

  /**
   * Construtor da Clase abstrata artefactos
   * Não aceita id nulo ou vazio
   * Não aceita peso inferior ou igual a zero
   * O valor cientifico não pode ser inferior ou igual a zero @param id the id
   *
   * @param descricao          the descricao
   * @param peso               the peso
   * @param valorCientifico    the valor cientifico
   * @param impactoOperacional the impacto operacional
   * @param dataDescoberta     the data descoberta
   */
  public Artefacto(int id, String descricao, double peso, double valorCientifico, int impactoOperacional, LocalDateTime dataDescoberta) {

    if (peso <= 0) {
      throw new IllegalArgumentException("Peso não pode ser inferior ou igual a 0");
    }
    if (valorCientifico <= 0) {
      throw new IllegalArgumentException("Valor cientifico não pode ser inferior ou igual a 0");
    }
    if (dataDescoberta == null) {
      throw new IllegalArgumentException("A data de descoberta não pode ser nula");
      }

    super(id, descricao);
    this.descricao = descricao;
    this.peso = peso;
    this.valorCientifico = valorCientifico;
    this.impactoOperacional = impactoOperacional;
    this.dataDescoberta = dataDescoberta;
  }

  //GETTERS

  /**
   * Obter descrição do artefacto
   * @return descricao
   */
  public String getDescricao() {
    return descricao;
  }

  /**
   * Obter Peso do artefacto
   * @return  peso
   */
  public double getPeso() { return peso;}

  /**
   * Obter Valor cientifico do artefacto
   * @return valor cientifico
   */
  public double getValorCientifico() {
    return valorCientifico;
  }

  /**
   * Obter Impacto Operacional do artefacto
   * @return impacto operacional
   */
  public int getImpactoOperacional() {
    return impactoOperacional;
  }

  /**
   * Obter Data de descoberta do artefacto
   * @return data descoberta
   */
  public LocalDateTime getDataDescoberta() {
    return dataDescoberta;
  }

  //SETTERS

  /**
   * Adicionar descrição
   * @param descricao descrição do Artefacto
   */
  public void setDescricao(String descricao) {
    setNome(descricao);
    this.descricao = descricao;
  }

  /**
   * Adicionar peso
   * @param peso do artefacto
   */
  public void setPeso(double peso) {
    if (peso <= 0) throw  new IllegalArgumentException("Peso não pode ser inferior ou igual a 0");
    this.peso = peso;
  }

  /**
   * Adicionar valor cientifico
   * @param valorCientifico do artefacto
   */
  public void setValorCientifico(double valorCientifico) {
    if (valorCientifico <= 0) throw new IllegalArgumentException("Valor cientifico não pode ser inferior ou igual a 0");
    this.valorCientifico = valorCientifico;
  }

  /**
   * Adicionar impacto opracional
   * @param impactoOperacional do artefacto
   */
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
    return Objects.equals(this.getId(), artefacto.getId());
  }

  @Override
  public int hashCode() {
    return this.hashCode();
  }


  /**
   * Função abstrata, cada artefacto tem um tipo de risco diferente @return  risco calculado (Double)
   */
  public abstract double calcularRisco();

  /**
   * Função abstrata, cada artefacto tem uma descrição unica @return descrição (String)
   */
  public abstract String descrever();

}