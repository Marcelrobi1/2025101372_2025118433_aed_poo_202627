package edu.ufp.inf.projlabyrinth.entidades;

import java.time.LocalDateTime;

/**
 * Clase de Material radioativo.
 */
public class MaterialRadioativo extends Artefacto implements Perigoso {

  private double nivelRadiacao;

  private double meiaVidaAnos;


  /**
   * Construtor de Material radioativo.
   *
   * @param id                 o id
   * @param descricao          a descricao
   * @param peso               o peso
   * @param valorCientifico    o valor cientifico
   * @param impactoOperacional o impacto operacional
   * @param dataDescoberta     a data descoberta
   * @param nivelRadiacao      o nivel radiacao não pode ser negativo nem zero
   * @param meiaVidaAnos       a meia vida anos não pode ser negativa nem zero
   */
  public MaterialRadioativo(int id, String descricao, double peso, double valorCientifico, int impactoOperacional, LocalDateTime dataDescoberta, double nivelRadiacao, double meiaVidaAnos) {
    if (nivelRadiacao <= 0) {
      throw new IllegalArgumentException("O nível de radiação não pode ser inferior ou igual a 0");
    }
    if (meiaVidaAnos <= 0) {
      throw new IllegalArgumentException("A meia-vida não pode ser inferior ou igual a 0");
    }

    super(id, descricao, peso, valorCientifico, impactoOperacional, dataDescoberta);

    this.nivelRadiacao = nivelRadiacao;
    this.meiaVidaAnos = meiaVidaAnos;
  }

  //GETTERS
  /**
   * Obter nivel radiacao.
   *
   * @return o nivel radiação
   */

  public double getNivelRadiacao() {
    return nivelRadiacao;
  }

  /**
   * Obter meia vida anos.
   *
   * @return a meia vida anos
   */
  public double getMeiaVidaAnos() {
    return meiaVidaAnos;
  }


  /**
   * Atribuir nivel radiacao.
   *
   * @param nivelRadiacao o nivel radiacao não pode ser negativo nem zero
   */
  public void setNivelRadiacao(double nivelRadiacao) {
    if (nivelRadiacao <= 0) {
      throw new IllegalArgumentException("O nível de radiação não pode ser inferior ou igual a 0");
    }
    this.nivelRadiacao = nivelRadiacao;
  }


  /**
   * Atribuir meia vida anos.
   *
   * @param meiaVidaAnos a meia vida anos não poder ser negativa nem zero
   */
  public void setMeiaVidaAnos(double meiaVidaAnos) {
    if (meiaVidaAnos <= 0) {
      throw new IllegalArgumentException("A meia-vida não pode ser inferior ou igual a 0");
    }
    this.meiaVidaAnos = meiaVidaAnos;
  }

  @Override
  public int getNivelPerigo() {
    return (int) Math.min(10, Math.max(1, Math.ceil(nivelRadiacao / 10.0)));
  }

  @Override
  public double calcularRisco() {
    return nivelRadiacao * getPeso();
  }

  @Override
  public String descrever() {
    return "Material Radioativo " + getId() + " (" + getDescricao() + ") | Radiação = " + nivelRadiacao +
            " | Meia-Vida = " + meiaVidaAnos + " anos | Perigo = " + getNivelPerigo() +
            "/10 | Peso = " + getPeso() + " | Risco = " + calcularRisco();
  }
}

