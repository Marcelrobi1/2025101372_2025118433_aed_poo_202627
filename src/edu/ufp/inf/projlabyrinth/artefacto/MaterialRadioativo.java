package edu.ufp.inf.projlabyrinth.artefacto;

import java.time.LocalDateTime;

public class MaterialRadioativo extends Artefacto implements Perigoso {

  public MaterialRadioativo(String id, String descricao, double peso, double valorCientifico, int impactoOperacional, LocalDateTime dataDescoberta, double nivelRadiacao, double meiaVidaAnos) {
    super(id, descricao, peso, valorCientifico, impactoOperacional, dataDescoberta);
    this.nivelRadiacao = nivelRadiacao;
    this.meiaVidaAnos = meiaVidaAnos;
  }

  private double nivelRadiacao;

  private double meiaVidaAnos;

  public double calcularRisco() {
  return 0.0;
  }
  public  String descrever() {return "";}
  public int getNivelPerigo() {
  return 0;
  }

}