package edu.ufp.inf.projlabyrinth.artefacto;

import java.time.LocalDateTime;

public class MaterialRadioativo extends Artefacto implements Perigoso {

  public MaterialRadioativo(String id, String descricao, double peso, double valorCientifico, int impactoOperacional, LocalDateTime dataDescoberta, double nivelRadiacao, double meiaVidaAnos) {

    super(id, descricao, peso, valorCientifico, impactoOperacional, dataDescoberta);
    if (nivelRadiacao <= 0) {
      throw new IllegalArgumentException("O nível de radiação não pode ser inferior ou igual a 0");
    }
    if (meiaVidaAnos <= 0) {
      throw new IllegalArgumentException("A meia-vida não pode ser inferior ou igual a 0");
    }
    this.nivelRadiacao = nivelRadiacao;
    this.meiaVidaAnos = meiaVidaAnos;
  }

  private double nivelRadiacao;

  private double meiaVidaAnos;

  public double getNivelRadiacao() {
    return nivelRadiacao;
  }

  public void setNivelRadiacao(double nivelRadiacao) {
    if (nivelRadiacao <= 0) {
      throw new IllegalArgumentException("O nível de radiação não pode ser inferior ou igual a 0");
    }
    this.nivelRadiacao = nivelRadiacao;
  }

  public double getMeiaVidaAnos() {
    return meiaVidaAnos;
  }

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

