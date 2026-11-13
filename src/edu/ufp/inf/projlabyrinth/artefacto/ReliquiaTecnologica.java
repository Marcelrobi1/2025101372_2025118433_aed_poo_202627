package edu.ufp.inf.projlabyrinth.artefacto;


import java.time.LocalDateTime;

public class ReliquiaTecnologica extends Artefacto {
  public ReliquiaTecnologica(String id, String descricao, double peso, double valorCientifico, int impactoOperacional, LocalDateTime dataDescoberta, String eraTecnologica, int complexidade) {
    super(id, descricao, peso, valorCientifico, impactoOperacional, dataDescoberta);
    this.eraTecnologica = eraTecnologica;
    this.complexidade = complexidade;
  }

  private String eraTecnologica;

  private int complexidade;

  public double calcularRisco() {
  return 0.0;
  };
  public String descrever() {return "";};

}