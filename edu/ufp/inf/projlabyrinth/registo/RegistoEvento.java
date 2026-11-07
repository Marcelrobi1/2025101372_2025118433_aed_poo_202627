package edu.ufp.inf.projlabyrinth.registo;

import java.time.LocalDateTime;
import String;

public abstract class RegistoEvento {

  private String id;

  private LocalDateTime timestamp;

  private String robotId;

  private String salaId;

  private double custoEnergia;

  
  public abstract String descrever();

}