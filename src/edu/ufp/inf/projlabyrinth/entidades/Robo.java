package edu.ufp.inf.projlabyrinth.entidades;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import java.time.LocalDate;
import java.util.Objects;

/**
 * The type Robo.
 */
public abstract class Robo extends Entidade {

  private String modelo;

  private EstadoRobo estado;

  private double bateria;

  private LocalDate versaoSistema;

  private Sala sala;

  private final List<Artefacto> artefactos =  new ArrayList<>();

  private final List<EstacaoManutencao> estacoes =new ArrayList<>();

  /**
   * Construtor da clase Robo
   *
   * @param id            identificador do Robo, não pode ser negativo
   * @param nome          nome do Robo
   * @param modelo        modelo de Robo
   * @param versaoSistema Versão de robo
   * @param sala          asginada ao Robo
   */
  public Robo(int id, String nome, String modelo,int bateria, LocalDate versaoSistema, Sala sala) {
    if (sala.getRobos().stream().anyMatch(r -> r.getId() == id)) {
      throw new IllegalArgumentException("Id ");
    }
    super(id, nome);
    this.modelo = modelo;
    this.estado = EstadoRobo.ATIVO;
    this.bateria = bateria;
    this.versaoSistema = versaoSistema;
    this.sala = sala;

    /** Condição: Se a sala não for nula então adicionar este robo à sala */
    if (sala != null) {
      sala.adicionarRobo(this);
    }
  }

  /*GETTERS da clase Robo*/


  /**
   * Obter estações.
   *
   * @return Lista não modrificavel de estações
   */
  public List<EstacaoManutencao> getEstacoes() {
    return Collections.unmodifiableList(estacoes);
  }

  /**
   * Obeter artefactos.
   *
   * @return Lista não modificavel de atefactos
   */
  public List<Artefacto> getArtefactos() {
    return Collections.unmodifiableList(artefactos);
  }

  /**
   * Obter sala.
   *
   * @return sala do Robo
   */
  public Sala getSala() {
    return sala;
  }

  /**
   * Obter versao sistema.
   *
   * @return a versão de sistema do Robo
   */
  public LocalDate getVersaoSistema() {
    return versaoSistema;
  }

  /**
   * Obter bateria.
   *
   * @return bateria do robo
   */
  public double getBateria() {
    return bateria;
  }

  /**
   * Obter estado.
   *
   * @return estado do Robo
   */
  public EstadoRobo getEstado() {
    return estado;
  }

  /**
   * Obter modelo.
   *
   * @return modelo do Robo
   */
  public String getModelo() {
    return modelo;
  }

  /**
   * Obter nome.
   *
   * @return nome do Robo
   */
  public String getNome() {
    return nome;
  }


  /*SETTERS da clase Robo*/

    /**Atribuir nome
     * Atibui o nome ao Robo
   * @param nome nome do robo
   */
  public void setNome(String nome) {
    this.nome = nome;
  }

  /**
   * Atribuir modelo.
   *Atribui o modelo ao Robo
   * @param modelo modelo do Robo
   */
  public void setModelo(String modelo) {
    this.modelo = modelo;
  }

  /**
   * Atribuir estado.
   * Atribui estado ao Robo
   * @param estado estado do robo
   */
  public void setEstado(EstadoRobo estado) {
    this.estado = estado;
  }

  /**
   * Carregar ou descarregar bateria.
   *Muda a porcentagem de bateria do robo
   * @param bateria the bateria
   */
  public void setBateria(double bateria) {
    if (bateria < 0 || bateria > 100) {
      throw new IllegalArgumentException("Bateria deve ser um valor entre 0 e 100");
    }
    this.bateria = bateria;
  }

  /**
   * Move o robô para a sala de destino.
   * Se estava noutra sala, sai dela primeiro. No fim, a sala atual é o destino.
   *
   * @param destino sala de destino (não pode ser nula)
   * @throws IllegalArgumentException se o destino for nulo
   * @throws IllegalStateException    se o robô não estiver ativo
   */
  public void mover(Sala destino) {
    if (destino == null){
      throw new IllegalArgumentException("Destino Nao pode ser nulo");
    }
    if (estado != EstadoRobo.ATIVO) {
      throw new IllegalStateException("O Robo deve estar ativo para se mover");
    }
    if (sala != null) {
      sala.removerRobo(this);
    }
    destino.adicionarRobo(this);
    this.sala = destino;
  }

  /**
   * Adiciona artefatos à lista de artefatos
   *
   * @param artefacto (não pode ser nula)
   * @throws IllegalArgumentException se o artefacto for nulo ou se a lista já contem o artefacto que se pretende adicionar
   */
  public void adicionarArtefacto(Artefacto artefacto) {
    if (artefacto == null) {
      throw new IllegalArgumentException("Artefacto Nao pode ser nulo");
    }
    if (!artefactos.contains(artefacto)) {artefactos.add(artefacto);}
    else {
        throw new IllegalArgumentException("Artefacto ja existe");
    }
  }

  /**
   * Função para remover artefactos
   *
   * @param artefacto artefacto a remover
   */
  public void removerArtefacto(Artefacto artefacto) {
    artefactos.remove(artefacto);
  }

  /**
   * Adiciona uma estação de manutenção à lista de estações.
   *
   * @param estacao estação para adicionar (não pode ser nula)
   * @throws IllegalArgumentException se a estação for nula
   */
  public void adicionarEstacao(EstacaoManutencao estacao) {
    if (estacao == null) {
      throw new IllegalArgumentException("Estacao Nao pode ser nulo");
    }
    if (!estacoes.contains(estacao)) {estacoes.add(estacao);}
  }

  /**
   * Função para remover estação
   *
   * @param estacao estação a remover
   */
  public void  removerEstacao(EstacaoManutencao estacao) {
    estacoes.remove(estacao);
  }

  /**
   * Função abstrata para descrever o Robo
   * Permite garantir que cada tipo de robo tenha a sua descrição personalizada
   *
   * @return the string
   */
  public abstract String descrever();

  // EQUALS, HASHCODE, ToSTRING
  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    Robo robo = (Robo) o;
    return Objects.equals(id, robo.id);
  }

  @Override
  public int hashCode() {
    return Objects.hashCode(id);
  }

  @Override
  public String toString() {
    return "Robo{id='" + id + "', nome='" + nome + "', modelo='" + modelo
            + "', estado=" + estado + ", bateria=" + bateria
            + ", versaoSistema=" + versaoSistema
            + ", sala=" + (sala != null ? sala.getId() : null)
            + ", artefactos=" + artefactos.size() + "}";
  }
}