package edu.ufp.inf.projlabyrinth.artefacto;

public class MaterialRadioativo extends Artefacto implements Perigoso {

  private double nivelRadiacao;

  private double meiaVidaAnos;

  public double calcularRisco() {
  return 0.0;
  }

  public int getNivelPerigo() {
  return 0;
  }

}