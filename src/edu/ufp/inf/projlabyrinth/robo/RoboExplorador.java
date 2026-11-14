package edu.ufp.inf.projlabyrinth.robo;

import edu.ufp.inf.projlabyrinth.labirinto.Sala;

import java.time.LocalDate;
/**Clase RoboExplorador
 * A sua Velocidade e alcance podem variar
 * Função principal é explorar a sala
 * */
public class RoboExplorador extends Robo {

  private double alcanceSensores;

  private double velocidade;
  /**Construtor da clase RoboExplorador
   * con validação do alcance e velocidad
   * */
  public RoboExplorador(String id, String nome, String modelo, double bateria, LocalDate versaoSistema, Sala sala, double alcanceSensores, double velocidade) {
    super(id, nome, modelo, bateria, versaoSistema, sala);
    if (alcanceSensores <= 0) {
      throw new IllegalArgumentException("O Alcance dos sensores nao pode ser negativo");
    }
    if (velocidade <= 0) {
      throw new IllegalArgumentException("A velocidade tem de ser positiva");
    }
    this.alcanceSensores = alcanceSensores;
    this.velocidade = velocidade;
  }

  /*GETTER Clase RoboExplorado*/

  /**Devolve a velocidade do Robo
   *@return velocidade atual*/
  public double getVelocidade() {
    return velocidade;
  }

  /**Devolve o Alcance do Robo
   *@return Alcance*/
  public double getAlcanceSensores() {
    return alcanceSensores;
  }

  /*SETTERS Clase RoboExplorador*/

  /**Establece o alcance de robo, so aceita valores positivos */
  public void setAlcanceSensores(double alcanceSensores) {
    if (alcanceSensores <= 0) {
      throw new IllegalArgumentException("O valor deve ser positivo");
    }
    this.alcanceSensores = alcanceSensores;
  }

  /**Establece a velocidade de robo, so aceita valores positivos */
  public void setVelocidade(double velocidade) {
    if (velocidade < 0) {
      throw new IllegalArgumentException("O valor deve ser positivo");
    }
    this.velocidade = velocidade;
  }

  /**Função explorar
   * O robo move-se na sala e gasta 5% de bateria, se a bateria for insuficiente a função setBateria Lança uma exeção*/

  public void explorar(Sala s) {
    if (getBateria() < 5) {
      throw new IllegalArgumentException("Bateria Insuficiente");
    }
    mover(s);
    setBateria(getBateria() - 5);
  }

  /**Função para describir o robo explorador*/
  @Override
  public String descrever() {
    return "Robo de Tipo Explorador \n id:" + getId() + "\n nome: " +  getNome() + "\n modelo: " + getModelo() + "\n bateria: " + getBateria() + "\n Velocidade: " + getVelocidade() + "\n Alcance: " + getAlcanceSensores();
  }

}