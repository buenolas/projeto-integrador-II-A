package br.edu.pucgoias.agenda;

public class AgendaException extends RuntimeException {
    public AgendaException(String mensagem) {
        super(mensagem);
    }

    public AgendaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
