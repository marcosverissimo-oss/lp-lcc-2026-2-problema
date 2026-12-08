package br.ufpb.dcx.lp.tarefas;

public class TarefaJaExisteException extends Exception {
    public TarefaJaExisteException(String mensagem) {
        super(mensagem);
    }
}
