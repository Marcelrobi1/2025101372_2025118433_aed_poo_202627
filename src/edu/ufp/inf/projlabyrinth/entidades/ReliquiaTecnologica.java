package edu.ufp.inf.projlabyrinth.entidades;


import java.time.LocalDateTime;

/**
 * Clase Reliquia tecnologica.
 */
public class ReliquiaTecnologica extends Artefacto {

  private String eraTecnologica;

  private int complexidade;

  /**
   * Construtor de Reliquia tecnologica.
   *
   * @param id                 o id
   * @param descricao          a descricao
   * @param peso               o peso
   * @param valorCientifico    o valor cientifico
   * @param impactoOperacional o impacto operacional
   * @param dataDescoberta     a data descoberta
   * @param eraTecnologica     a era tecnologica
   * @param complexidade       a complexidade
   */
  public ReliquiaTecnologica(int id, String descricao, double peso, double valorCientifico, int impactoOperacional, LocalDateTime dataDescoberta, String eraTecnologica, int complexidade) {
    if (eraTecnologica == null || eraTecnologica.isBlank()) {
      throw new IllegalArgumentException("A era tecnologica não pode ser vazia");
    }
    if (complexidade <= 0) {
      throw new IllegalArgumentException("A complexidade não pode ser inferior ou igual a 0");
    }

    super(id, descricao, peso, valorCientifico, impactoOperacional, dataDescoberta);


    this.eraTecnologica = eraTecnologica;
    this.complexidade = complexidade;
  }

  /**
   * Obter era tecnologica.
   *
   * @return a era tecnologica
   */
  public String getEraTecnologica() {
    return eraTecnologica;
  }

  /**
   * Atribuir era tecnologica.
   *
   * @param eraTecnologica a era tecnologica não pode ser null ou vazio
   */
  public void setEraTecnologica(String eraTecnologica) {
    if (eraTecnologica == null || eraTecnologica.isBlank()) {
      throw new IllegalArgumentException("A era tecnologica não pode ser vazia");
    }
    this.eraTecnologica = eraTecnologica;
  }

  /**
   * Obter a complexidade.
   *
   * @return a complexidade
   */
  public int getComplexidade() {
    return complexidade;
  }

  /**
   * Atribuir complexidade.
   *
   * @param complexidade a complexidade não pode ser inferior ou igual a zero
   */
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