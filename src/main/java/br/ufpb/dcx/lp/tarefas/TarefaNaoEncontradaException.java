package br.ufpb.dcx.lp.tarefas;

public class TarefaNaoEncontradaException extends Exception {
    public TarefaNaoEncontradaException(String mensagem) {
        super(mensagem);
    }
}
