package edu.ufp.inf.projlabyrinth.artefacto;


import java.time.LocalDateTime;

public class ReliquiaTecnologica extends Artefacto {

  private String eraTecnologica;

  private int complexidade;

  public ReliquiaTecnologica(String id, String descricao, double peso, double valorCientifico, int impactoOperacional, LocalDateTime dataDescoberta, String eraTecnologica, int complexidade) {

    super(id, descricao, peso, valorCientifico, impactoOperacional, dataDescoberta);

    if (eraTecnologica == null || eraTecnologica.isBlank()) {
      throw new IllegalArgumentException("A era tecnologica não pode ser vazia");
    }
    if (complexidade <= 0) {
      throw new IllegalArgumentException("A complexidade não pode ser inferior ou igual a 0");
    }
    this.eraTecnologica = eraTecnologica;
    this.complexidade = complexidade;
  }

  public String getEraTecnologica() {
    return eraTecnologica;
  }

  public void setEraTecnologica(String eraTecnologica) {
    if (eraTecnologica == null || eraTecnologica.isBlank()) {
      throw new IllegalArgumentException("A era tecnologica não pode ser vazia");
    }
    this.eraTecnologica = eraTecnologica;
  }

  public int getComplexidade() {
    return complexidade;
  }

  public void setComplexidade(int complexidade) {
    if (complexidade <= 0) {
      throw new IllegalArgumentException("A complexidade não pode ser inferior ou igual a 0");
    }
    this.complexidade = complexidade;
  }

  @Override
  public double calcularRisco() {
    return complexidade * getImpactoOperacional();
  }

  @Override
  public String descrever() {
    return "Relíquia " + getId() + " (" + getDescricao() + ") | Era = " + eraTecnologica +
            " | Complexidade = " + complexidade + " | Peso = " + getPeso() +
            " | Risco = " + calcularRisco();
  }

}