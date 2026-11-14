package edu.ufp.inf.projlabyrinth.robo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import edu.ufp.inf.projlabyrinth.artefacto.Artefacto;
import edu.ufp.inf.projlabyrinth.labirinto.EstacaoManutencao;
import edu.ufp.inf.projlabyrinth.labirinto.Sala;
import java.time.LocalDate;
import java.util.Objects;
/** Clase Abstrata Robo
 * Define as carateristicas gerais de qualquer tipo de robo: id, nome, modelo, estado, bateria, versao, sala onde esta, lista de artefatos e esta&ccedil;&otilde;es de manuten&ccedil;&atilde;o
 * */

public abstract class Robo {

  private final String id;

  private String nome;

  private String modelo;

  private EstadoRobo estado;

  private double bateria;

  private LocalDate versaoSistema;

  private Sala sala;

  private final List<Artefacto> artefactos =  new ArrayList<>();

  private final List<EstacaoManutencao> estacoes =new ArrayList<>();


  public Robo(String id, String nome, String modelo, double bateria, LocalDate versaoSistema, Sala sala) {
    if (id == null || id.isEmpty()) {
      throw new IllegalArgumentException("Id nao pode ser null");
    }else if (bateria < 0 || bateria > 100) {
      throw new IllegalArgumentException("Bateria deve ser um valor entre 0 e 100");
    }
    this.id = id;
    this.nome = nome;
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

  /**GETTERS da clase Robo
   * Metodos getEstacoes e getArtefatos, devolvem um ArrayList que não pode ser modificado
   * Metodos para obter os atributos da clase
   * */


  public List<EstacaoManutencao> getEstacoes() {
    return Collections.unmodifiableList(estacoes);
  }

  public List<Artefacto> getArtefactos() {
    return Collections.unmodifiableList(artefactos);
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

  /**SETTERS da clase Robo
   * Verificação no metodo setBateria para garantir que a bateria sempre for um valor entre 0 e 100
   * metodos para mudar o estado, nome e modelo do robo.
   * */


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
   * @throws IllegalStateException se o robô não estiver ativo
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
   * @param artefacto  (não pode ser nula)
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
  /**Função para remover artefactos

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

  /**Função para remover estação

   * @param estacao estação a remover
   */
  public void  removerEstacao(EstacaoManutencao estacao) {
    estacoes.remove(estacao);
  }

  /**Função abstrata para descrever o Robo
   * Permite garantir que cada tipo de robo tenha a sua descrição personalizada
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