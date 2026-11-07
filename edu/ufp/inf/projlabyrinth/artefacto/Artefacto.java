package edu.ufp.inf.projlabyrinth.artefacto;

import java.time.LocalDateTime;
import String;

public abstract class Artefacto {

  private String id;

  private String descricao;

  private double peso;

  private double valorCientifico;

  private int impactoOperacional;

  private LocalDateTime dataDescoberta;

    
  public abstract double calcularRisco();

  public abstract String descrever();

}