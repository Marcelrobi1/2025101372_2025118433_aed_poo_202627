package edu.ufp.inf.projlabyrinth.labirinto;

import edu.ufp.inf.projlabyrinth.artefacto.Artefacto;
import edu.ufp.inf.projlabyrinth.registo.RegistoEvento;
import edu.ufp.inf.projlabyrinth.robo.Robo;

import java.util.List;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Representa uma Sala dentro do labirinto (nó da rede).
 * Cada sala é responsável por gerir o seu próprio inventário de robôs,
 * artefactos, estações de manutenção e o histórico de eventos.
 */

public class Sala {

  private String id;

  private String codigo;

  private TipoZona tipoZona;

  private int nivelSeguranca;

  private double indicePerigo;

  private LocalDate dataDeteccao;

  private List<Robo> robos;

  private List<RegistoEvento> eventos;

  private List<Artefacto> artefactos;

  private List<EstacaoManutencao> estacoes;

  /**
   * Construtor principal da Sala.
   * Inicializa as listas de gestão e valida as regras de negócio.
   *
   * @param id Identificador único da sala.
   * @param codigo Código alfanumérico da sala.
   * @param tipoZona O tipo ou categoria da zona (ex: LABORATORIO, REATOR).
   * @param nivelSeguranca Nível de segurança exigido (não pode ser negativo).
   * @param indicePerigo Índice de perigo ambiental (não pode ser negativo).
   * @param dataDeteccao Data em que a sala foi descoberta ou registada.
   */
  public Sala(String id, String codigo, TipoZona tipoZona, int nivelSeguranca, double indicePerigo, LocalDate dataDeteccao) {

    // Validações
    if (id == null || id.trim().isEmpty()) {
      throw new IllegalArgumentException("O ID da sala não pode ser nulo!");
    }
    if (codigo == null || codigo.trim().isEmpty()) {
      throw new IllegalArgumentException("O código da sala não pode ser nulo!");
    }
    if (tipoZona == null) {
      throw new IllegalArgumentException("O tipo de Zona tem de ser definido!");
    }
    if (nivelSeguranca < 0) {
      throw new IllegalArgumentException("O nível de segurança não pode ser negativo!");
    }
    if (dataDeteccao == null) {
      throw new IllegalArgumentException("A data de deteção não pode ser nula!");
    }
    if (indicePerigo < 0.0) {
      throw new IllegalArgumentException("O índice de perigo não pode ser negativo!");
    }

    this.id = id;
    this.codigo = codigo;
    this.tipoZona = tipoZona;
    this.nivelSeguranca = nivelSeguranca;
    this.indicePerigo = indicePerigo;
    this.dataDeteccao = dataDeteccao;

    this.robos = new ArrayList<>();
    this.eventos = new ArrayList<>();
    this.artefactos = new ArrayList<>();
    this.estacoes = new ArrayList<>();
  }

  /**
   * Verifica se a sala apresenta risco elevado para os robôs.
   *
   * @return true se o índice de perigo for superior a 50.0, false caso contrário.
   */
  public boolean ePerigosa() {
    return this.indicePerigo > 50.00;
  }

  //GESTÃO DAS LISTAS

  // Robôs
  public void adicionarRobo(Robo r) {
    if (r != null && !this.robos.contains(r)) {
      this.robos.add(r);
    }
  }

  public void removerRobo(Robo r) {
    this.robos.remove(r);
  }

  public boolean contemRobo(Robo r) {
    if (r == null) {
      return false;
    }
    return this.robos.contains(r);
  }

  // Artefactos
  public void adicionarArtefacto(Artefacto a) {
    if (a != null && !this.artefactos.contains(a)) {
      this.artefactos.add(a);
    }
  }

  public void removerArtefacto(Artefacto a) {
    this.artefactos.remove(a);
  }

  // Estações de Manutenção
  public void adicionarEstacao(EstacaoManutencao e) {
    if (e != null && !this.estacoes.contains(e)) {
      this.estacoes.add(e);
    }
  }

  public void removerEstacao(EstacaoManutencao e) {
    this.estacoes.remove(e);
  }

  // Registos de Eventos (Um registo histórico é para manter logo nao faz sentido remover eventos)
  public void adicionarEvento(RegistoEvento evento) {
    if (evento != null) {
      this.eventos.add(evento);
    }
  }

  //GETTERS

  public String getId() {
    return id;
  }

  public String getCodigo() {
    return codigo;
  }

  public TipoZona getTipoZona() {
    return tipoZona;
  }

  public int getNivelSeguranca() {
    return nivelSeguranca;
  }

  public double getIndicePerigo() {
    return indicePerigo;
  }

  public LocalDate getDataDeteccao() {
    return dataDeteccao;
  }

  // EQUALS, HASHCODE & TOSTRING

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Sala sala = (Sala) o;
    // Duas salas são iguais se tiverem exatamente o mesmo ID
    return id.equals(sala.id);
  }

  @Override
  public int hashCode() {
    // Gera um código numérico baseado no ID da sala
    return id.hashCode();
  }

  @Override
  public String toString() {
    return "Sala{" +
            "id='" + id + '\'' +
            ", codigo='" + codigo + '\'' +
            ", tipoZona=" + tipoZona +
            ", nivelSeguranca=" + nivelSeguranca +
            ", indicePerigo=" + indicePerigo +
            ", dataDeteccao=" + dataDeteccao +
            '}';
  }

}