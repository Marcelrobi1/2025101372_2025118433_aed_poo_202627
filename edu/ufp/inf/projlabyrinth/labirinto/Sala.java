package edu.ufp.inf.projlabyrinth.labirinto;

import java.util.List;
import java.time.LocalDate;
import String;

public class Sala {

  private String id;

  private String codigo;

  private TipoZona tipoZona;

  private int nivelSeguranca;

  private double indicePerigo;

  private LocalDate dataDeteccao;

    /**
    * 
    *
   */
  public List<Robo> robos;
    /**
    * 
    *
   */
  public List<RegistoEvento> eventos;
    /**
    * 
    *
   */
  public List<Artefacto> artefactos;
    /**
    * 
    *
   */
  public List<EstacaoManutencao> estacoes;

  public boolean ePerigosa() {
  return false;
  }

}