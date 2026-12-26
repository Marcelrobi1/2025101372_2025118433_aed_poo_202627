package edu.ufp.inf.projlabyrinth.registo;

import java.time.LocalDateTime;

/**
 * Regista o percurso de um robô entre duas salas do labirinto.
 * A sala de destino também é guardada como a sala associada ao evento.
 */
public class RegistoPercurso extends RegistoEvento {

  private int salaOrigemId;

  private int salaDestinoId;

    /**
     * Cria um registo de percurso com a data e hora atuais.
     * @param id identificador do registo
     * @param timestamp data e hora do percurso
     * @param salaOrigemId identificador da sala de origem, que não pode ser negativo
     * @param salaDestinoId identificador da sala de destino, que não pode ser negativo
     * @param robotId identificador do robô que efetuou o percurso
     * @throws IllegalArgumentException se algum identificador obrigatório for negativo
     */
    public RegistoPercurso(int id, LocalDateTime timestamp, int robotId, int salaOrigemId, int salaDestinoId) {
        super(id, timestamp, robotId, salaDestinoId);

        if (salaOrigemId < 0) {
            throw new IllegalArgumentException("O ID da sala de origem não pode ser negativo!");
        }
        this.salaOrigemId = salaOrigemId;
        this.salaDestinoId = salaDestinoId;
    }


  //GETTERS & SETTERS
    /**
     * Obtém o identificador da sala de origem do percurso.
     * @return identificador da sala de origem
     */
    public int getSalaOrigemId() {
        return salaOrigemId;
    }


    /**
     * Obtém o identificador da sala de destino do percurso.
     * @return identificador da sala de destino
     */
    public int getSalaDestinoId() {
        return salaDestinoId;
    }


    /**
     * Produz uma descrição textual do percurso, incluindo o instante, o robô
     * e as salas de origem e destino.
     * @return descrição do evento de percurso
     */
    @Override
    public String descrever() {
        return "[" + getTimestamp() + "] Percurso: O Robô '" + getRobotId() +
                "' deslocou-se da sala '" + salaOrigemId + "' para a sala '" + getSalaId() + "'.";
    }
}