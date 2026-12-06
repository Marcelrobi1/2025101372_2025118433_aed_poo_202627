package edu.ufp.inf.projlabyrinth.entidades;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Representa uma estação de manutenção associada a uma sala do labirinto.
 * Guarda a informação sobre os serviços disponibilizados, a capacidade e o
 */
public class EstacaoManutencao extends Sala {

  private TipoServico tipoServico;

  /**
   * Cria uma estação de manutenção com os dados indicados.
   * @param id, identificador da estação de manutenção
   * @param nome, nome da estação
   * @param tipoZona, tipo de zona da estação
   * @param nivelSeguranca, nível de segurança da estação
   * @param indicePerigo, índice de perigo da estação
   * @param dataDeteccao, data de deteção da estação
   * @param tipoServico tipo de serviço, que não pode ser nulo
   * @throws IllegalArgumentException se algum dos dados obrigatórios for inválido
   */
  public EstacaoManutencao(int id, String nome, TipoZona tipoZona, int nivelSeguranca,
                           double indicePerigo, LocalDate dataDeteccao, TipoServico tipoServico) {

    // Validações

    if (tipoServico == null) {
      throw new IllegalArgumentException("O tipo de serviço não pode ser nulo!");
    }
    super(id, nome, tipoZona, nivelSeguranca, indicePerigo, dataDeteccao);
    this.tipoServico = tipoServico;
  }

  /**
   * Obtém o tipo de serviço disponibilizado pela estação.
   * @return tipo de serviço
   */
  public TipoServico getTipoServico() {
    return tipoServico;
  }


  /**Atribui o Tipo de serviço
   * @param tipoServico não pode ser null
   * @throws IllegalArgumentException se o tipo de serviço for null
   */
  public void setTipoServico(TipoServico tipoServico) {
    if (tipoServico == null) {
      throw new IllegalArgumentException("O tipo de serviço não pode ser nulo!");
    }
    this.tipoServico = tipoServico;
  }


  /**
   * Realiza o atendimento completo de um robô na estação de manutenção.
   * Verifica se o robô está na mesma sala, repara robôs avariados e recarrega
   * a bateria até 100%.
   * @param r robô a atender, que não pode ser nulo
   * @return {@code true} se o robô foi reparado ou recarregado; {@code false} caso contrário
   * @throws IllegalArgumentException se o robô for nulo
   * @throws IllegalStateException se o robô não estiver na sala da estação ou estiver inativo
   */
  public boolean atender(Robo r) {

    if (r == null) {
      throw new IllegalArgumentException("O robô não pode ser nulo!");
    }
    if (!this.contemRobo(r)) {
      throw new IllegalStateException("O robô não está na estação de manutenção!");
    }
    if (r.getEstado() == EstadoRobo.INATIVO) {
      throw new IllegalStateException("O robô está inativo e não pode ser atendido!");
    }
    boolean atendido = false;

    // Reparação
    if (r.getEstado() == EstadoRobo.AVARIADO && tipoServico.equals(TipoServico.REPARACAO)) {
      r.setEstado(EstadoRobo.ATIVO);
      atendido = true;
    }

    // Recarregamento
    if (r.getBateria() < 100.0 && tipoServico.equals(TipoServico.CARGA)) {
      r.setBateria(100.0);
      atendido = true;
    }
    r.adicionarEstacao(this);
    return atendido;
  }

  // TOSTRING

  /**
   * Devolve uma representação textual da estação.
   * @return representação textual com o identificador, nome, tipo de serviço e identificador da sala associada
   */
  @Override
  public String toString() {
    return "EstacaoManutencao{" +
            "id='" + this.getId() + '\'' +
            ", nome='" + this.getNome() + '\'' +
            ", tipoServico='" + tipoServico + '\'' +
            '}';
  }
}
