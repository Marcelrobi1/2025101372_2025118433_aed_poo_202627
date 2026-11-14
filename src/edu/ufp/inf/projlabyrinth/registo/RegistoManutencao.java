package edu.ufp.inf.projlabyrinth.registo;


/**
 * Regista uma manutenção efetuada a um robô numa estação.
 * Guarda o nível da bateria antes e depois do atendimento e indica se o robô
 * foi reparado.
 */
public class RegistoManutencao extends RegistoEvento {

  private String estacaoId;

  private double bateriaAntes;

  private double bateriaDepois;

  private boolean reparado;

  /**
   * Produz uma descrição textual da manutenção, incluindo o instante, o robô,
   * a estação, os níveis de bateria antes e depois e o resultado da reparação.
   * @return descrição do evento de manutenção
   */
  @Override
  public String descrever() {
      return "[" + getTimestamp() + "] O Robô '" + getRobotId() +
          "' chegou a estação " + estacaoId + " com '" + bateriaAntes + "'% e saiu com '" + bateriaDepois + "'% | Reparado: " + reparado + ".";
  }


  // GETTERS & SETTERS
    /**
     * Obtém o identificador da estação onde foi efetuada a manutenção.
     * @return identificador da estação
     */
    public String getEstacaoId() {
        return estacaoId;
    }

    /**
     * Altera o identificador da estação onde foi efetuada a manutenção.
     * @param estacaoId novo identificador da estação, que não pode ser nulo nem vazio
     * @throws IllegalArgumentException se o identificador for nulo ou vazio
     */
    public void setEstacaoId(String estacaoId) {
        if (estacaoId == null || estacaoId.trim().isEmpty()) {
            throw new IllegalArgumentException("O ID da estação não pode ser nulo ou vazio!");
        }
        this.estacaoId = estacaoId;
    }

    /**
     * Obtém o nível de bateria do robô antes da manutenção.
     * @return nível de bateria anterior à manutenção
     */
    public double getBateriaAntes() {
        return bateriaAntes;
    }

    /**
     * Altera o nível de bateria do robô antes da manutenção.
     * @param bateriaAntes novo nível de bateria, entre 0 e 100
     * @throws IllegalArgumentException se o nível de bateria estiver fora do intervalo de 0 a 100
     */
    public void setBateriaAntes(double bateriaAntes) {
        if (bateriaAntes < 0.0 || bateriaAntes > 100.0) {
            throw new IllegalArgumentException("O valor da bateria antes da manutenção deve estar entre 0 e 100!");
        }
        this.bateriaAntes = bateriaAntes;
    }

    /**
     * Obtém o nível de bateria do robô depois da manutenção.
     * @return nível de bateria posterior à manutenção
     */
    public double getBateriaDepois() {
        return bateriaDepois;
    }

    /**
     * Altera o nível de bateria do robô depois da manutenção.
     * @param bateriaDepois novo nível de bateria, entre 0 e 100
     * @throws IllegalArgumentException se o nível de bateria estiver fora do intervalo de 0 a 100
     */
    public void setBateriaDepois(double bateriaDepois) {
        if (bateriaDepois < 0.0 || bateriaDepois > 100.0) {
            throw new IllegalArgumentException("O valor da bateria depois da manutenção deve estar entre 0 e 100!");
        }
        this.bateriaDepois = bateriaDepois;
    }

    /**
     * Verifica se o robô foi reparado durante a manutenção.
     * @return {@code true} se o robô foi reparado; {@code false} caso contrário
     */
    public boolean isReparado() {
        return reparado;
    }

    /**
     * Define se o robô foi reparado durante a manutenção.
     * @param reparado {@code true} se o robô foi reparado; {@code false} caso contrário
     */
    public void setReparado(boolean reparado) {
        this.reparado = reparado;
    }

    /**
     * Cria um registo de manutenção com a data e hora atuais.
     * @param id identificador do registo
     * @param estacaoId identificador da estação, que não pode ser nulo nem vazio
     * @param bateriaAntes nível de bateria anterior à manutenção, entre 0 e 100
     * @param bateriaDepois nível de bateria posterior à manutenção, entre 0 e 100
     * @param reparado indica se o robô foi reparado
     * @param robotId identificador do robô atendido
     * @param salaId identificador da sala onde ocorreu a manutenção
     * @throws IllegalArgumentException se o identificador da estação for nulo ou vazio,
     *                                  ou se algum nível de bateria estiver fora do intervalo de 0 a 100
     */
    public RegistoManutencao(String id, String estacaoId, double bateriaAntes, double bateriaDepois, boolean reparado, String robotId, String salaId) {
        super(id, java.time.LocalDateTime.now(), robotId, salaId);

        if (estacaoId == null || estacaoId.trim().isEmpty()) {
        throw new IllegalArgumentException("O ID da estação não pode ser nulo ou vazio!");
        }
        if (bateriaAntes < 0.0 || bateriaAntes > 100.0) {
        throw new IllegalArgumentException("O valor da bateria antes da manutenção deve estar entre 0 e 100!");
        }
        if (bateriaDepois < 0.0 || bateriaDepois > 100.0) {
        throw new IllegalArgumentException("O valor da bateria depois da manutenção deve estar entre 0 e 100!");
        }

        this.estacaoId = estacaoId;
        this.bateriaAntes = bateriaAntes;
        this.bateriaDepois = bateriaDepois;
        this.reparado = reparado;
    }
}