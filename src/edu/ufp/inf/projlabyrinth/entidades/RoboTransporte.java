package edu.ufp.inf.projlabyrinth.entidades;

import java.time.LocalDate;

/**Clase RoboTransporte
 * Pode transportar artefactos e tem uma capacidade carga maxima*/
public class RoboTransporte extends Robo {

  private double capacidadeCarga;

  private double cargaAtual;

  /**Construtor da clase Robotransporte com validação da capacidade de carga e carga atual (não pode ser negativa)*/
  public RoboTransporte(int id, String nome, String modelo, int bateria, LocalDate versaoSistema, Sala sala, double capacidadeCarga, double cargaAtual) {
    if (capacidadeCarga < 0 || cargaAtual < 0) {
      throw new IllegalArgumentException("A capacidade de carga ou a carga atual não pode ser negativa");
    }
    super(id, nome, modelo, bateria,versaoSistema, sala);

    this.capacidadeCarga = capacidadeCarga;
    this.cargaAtual = cargaAtual;
  }
  /*GETTERS RoboTransporte*/

  /** Permite obter a Capacidade de carga do robo */
  public double getCapacidadeCarga() {
    return capacidadeCarga;
  }

  /**Permite obter a carga atual do robo
   * Percorre o array de artefactos do robo e soma o peso do artefacto
   * @return peso total dos artefactos*/
  public double getCargaAtual() {
    double total = 0;
    for (Artefacto a : getArtefactos()) {
      total += a.getPeso();
    }
    return total;
  }

  /*SETTERS RoboTransporte*/

  /** Asigna a Capacidad de Carga
   * @throws  IllegalArgumentException se a capacidade de carga for negativa
   * @throws  IllegalArgumentException se a capacidade de carga for inferior a carga atual
   * */

  public void setCapacidadeCarga(double capacidadeCarga) {
    if (capacidadeCarga < 0) {
        throw new IllegalArgumentException("A capacidade de carga nao pode ser negativa");
    }
    if (capacidadeCarga < getCargaAtual()) {
      throw new IllegalArgumentException("Capacidade de carga não pode ser inferior a sua carga atual");
    }
    this.capacidadeCarga = capacidadeCarga;

  }

  /** Asigna a a Carga atual
   * @throws  IllegalArgumentException se a carga recebida for negativa*/

  public void setCargaAtual(double cargaAtual) {
    if (cargaAtual < 0) {
      throw new IllegalArgumentException("A carga nao pode ser negativa");
    }
    this.cargaAtual = cargaAtual;
  }

  /**Função transportar Devolve true se a carga atual mais o peso não ultrapassar a capacidade de carga, caso contrario devolve false*/
  public boolean transportar(Artefacto a, Sala s) {
    if (a == null) throw new IllegalArgumentException("Artefacto nulo");
    if (s== null) throw new  IllegalArgumentException("Sala nulo");
    if (getBateria() < 5) throw new IllegalArgumentException("Bateria Insuficiente");
    if (getCargaAtual() + a.getPeso() > capacidadeCarga) {
      return false;
    }
    adicionarArtefacto(a);
    mover(s);
    setBateria(getBateria() - 5);
    return true;
  }

  /**Descreve o Robo de tipo Transporte*/
  @Override
  public String descrever() {
    return  "Robo de Tipo Transporte \n id:" + getId() + "\n nome: " +  getNome() + "\n modelo: " + getModelo() + "\n bateria: " + getBateria() + "\n Capacidade de carga: " + this.capacidadeCarga + "\n Carga Atual: " + this.cargaAtual;
  }

}