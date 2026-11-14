package edu.ufp.inf.projlabyrinth.registo;

/**
 * Regista o percurso de um robô entre duas salas do labirinto.
 * A sala de destino também é guardada como a sala associada ao evento.
 */
public class RegistoPercurso extends RegistoEvento {

  private String salaOrigemId;

  private String salaDestinoId;

  //GETTERS & SETTERS
    /**
     * Obtém o identificador da sala de origem do percurso.
     * @return identificador da sala de origem
     */
    public String getSalaOrigemId() {
        return salaOrigemId;
    }

    /**
     * Altera o identificador da sala de origem do percurso.
     * @param salaOrigemId novo identificador da sala de origem
     */
    public void setSalaOrigemId(String salaOrigemId) {
        this.salaOrigemId = salaOrigemId;
    }

    /**
     * Obtém o identificador da sala de destino do percurso.
     * @return identificador da sala de destino
     */
    public String getSalaDestinoId() {
        return salaDestinoId;
    }

    /**
     * Altera o identificador da sala de destino do percurso.
     * @param salaDestinoId novo identificador da sala de destino
     */
    public void setSalaDestinoId(String salaDestinoId) {
        this.salaDestinoId = salaDestinoId;
    }

    /**
     * Cria um registo de percurso com a data e hora atuais.
     * @param id identificador do registo
     * @param salaOrigemId identificador da sala de origem, que não pode ser nulo nem vazio
     * @param salaDestinoId identificador da sala de destino, que não pode ser nulo nem vazio
     * @param robotId identificador do robô que efetuou o percurso
     * @throws IllegalArgumentException se algum identificador obrigatório for nulo ou vazio
     */
    public RegistoPercurso(String id, String salaOrigemId, String salaDestinoId, String robotId) {
        super(id, java.time.LocalDateTime.now(), robotId, salaDestinoId);

        if (salaOrigemId == null || salaOrigemId.trim().isEmpty()) {
        throw new IllegalArgumentException("O ID da sala de origem não pode ser nulo ou vazio!");
        }
        if (salaDestinoId == null || salaDestinoId.trim().isEmpty()) {
        throw new IllegalArgumentException("O ID da sala de destino não pode ser nulo ou vazio!");
        }

        this.salaOrigemId = salaOrigemId;
        this.salaDestinoId = salaDestinoId;
    }

    /**
     * Produz uma descrição textual do percurso, incluindo o instante, o robô
     * e as salas de origem e destino.
     * @return descrição do evento de percurso
     */
    @Override
    public String descrever() {
        return "[" + getTimestamp() + "] Percurso: O Robô '" + getRobotId() +
                "' deslocou-se da sala '" + salaOrigemId + "' para a sala '" + salaDestinoId + "'.";
    }
}