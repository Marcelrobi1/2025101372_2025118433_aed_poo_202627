package edu.ufp.inf.projlabyrinth.robo;

import java.util.List;
import edu.ufp.inf.projlabyrinth.labirinto.Sala;
import java.time.LocalDate;
import String;

public abstract class Robo {

  private String id;

  private String nome;

  private String modelo;

  private EstadoRobo estado;

  private double bateria;

  private LocalDate versaoSistema;

    public Sala sala;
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

  public void mover(Sala destino) {
  }

  public abstract String descrever();

}