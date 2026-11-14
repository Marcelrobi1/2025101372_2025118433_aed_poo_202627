package edu.ufp.inf.projlabyrinth.robo;

import java.util.ArrayList;
import java.util.List;

import edu.ufp.inf.projlabyrinth.artefacto.Artefacto;
import edu.ufp.inf.projlabyrinth.labirinto.EstacaoManutencao;
import edu.ufp.inf.projlabyrinth.labirinto.Sala;
import java.time.LocalDate;


public abstract class Robo {

  private final String id;

  private String nome;

  private String modelo;

  private EstadoRobo estado;

  private double bateria;

  private LocalDate versaoSistema;

  public Sala sala;

  private final List<Artefacto> artefactos =  new ArrayList<>();

  private final List<EstacaoManutencao> estacoes =new ArrayList<>();

  public Robo(String id, String nome, String modelo, double bateria, LocalDate versaoSistema, Sala sala) {
    if (id == null) {
      throw new IllegalArgumentException("Id nao pode ser null");
    }else if (bateria <= 0 || bateria > 100) {
      throw new IllegalArgumentException("Bateria deve ser um valor entre 0 e 100");
    }
    this.id = id;
    this.nome = nome;
    this.modelo = modelo;
    this.estado = EstadoRobo.ATIVO;
    this.bateria = bateria;
    this.versaoSistema = versaoSistema;
    this.sala = sala;
  }

  //GETTERS


  public List<EstacaoManutencao> getEstacoes() {
    return estacoes;
  }

  public List<Artefacto> getArtefactos() {
    return artefactos;
  }

  public Sala getSala() {
    return sala;
  }

  public LocalDate getVersaoSistema() {
    return versaoSistema;
  }

  public double getBateria() {
    return bateria;
  }

  public EstadoRobo getEstado() {
    return estado;
  }

  public String getModelo() {
    return modelo;
  }

  public String getNome() {
    return nome;
  }

  public String getId() {
    return id;
  }

  //SETTERS


  public void setNome(String nome) {
    this.nome = nome;
  }

  public void setModelo(String modelo) {
    this.modelo = modelo;
  }

  public void setEstado(EstadoRobo estado) {
    this.estado = estado;
  }

  public void setBateria(double bateria) {
    if (bateria <= 0 || bateria > 100) {
      throw new IllegalArgumentException("Bateria deve ser um valor entre 0 e 100");
    }
    this.bateria = bateria;
  }

  public void mover(Sala destino) {
    if (estado != EstadoRobo.ATIVO) {
      throw new IllegalStateException("O Robo deve estar ativo para se mover nesta sala");
    }
    if (destino == null){
      throw new IllegalArgumentException("Destino Nao pode ser nulo");
    }
  }

  public abstract String descrever();

}