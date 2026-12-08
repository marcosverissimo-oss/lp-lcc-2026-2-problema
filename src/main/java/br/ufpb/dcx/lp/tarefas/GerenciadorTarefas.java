package br.ufpb.dcx.lp.tarefas;

import java.util.List;

public interface GerenciadorTarefas {
    void cadastrarTarefa(Tarefa tarefa) throws TarefaJaExisteException;

    Tarefa buscarTarefa(String descricao, String categoria) throws TarefaNaoEncontradaException;

    List<Tarefa> pesquisarTarefasPorCategoria(String categoria);

    void removerTarefa(String descricao, String categoria) throws TarefaNaoEncontradaException;
}
