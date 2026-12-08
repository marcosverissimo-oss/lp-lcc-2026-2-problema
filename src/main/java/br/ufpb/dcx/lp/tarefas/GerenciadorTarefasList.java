package br.ufpb.dcx.lp.tarefas;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefasList implements GerenciadorTarefas {
    private List<Tarefa> tarefas;

    public GerenciadorTarefasList() {
        this.tarefas = new ArrayList<>();
    }

    @Override
    public void cadastrarTarefa(Tarefa tarefa) throws TarefaJaExisteException {
        if (tarefa == null) {
            throw new IllegalArgumentException("A tarefa não pode ser nula.");
        }
        if (this.tarefas.contains(tarefa)) {
            throw new TarefaJaExisteException(
                    "Já existe uma tarefa cadastrada com a descrição '" + tarefa.getDescricao()
                            + "' na categoria '" + tarefa.getCategoria() + "'."
            );
        }
        this.tarefas.add(tarefa);
    }

    @Override
    public Tarefa buscarTarefa(String descricao, String categoria) throws TarefaNaoEncontradaException {
        for (Tarefa t : this.tarefas) {
            if (iguaisComSeguranca(t.getDescricao(), descricao) && iguaisComSeguranca(t.getCategoria(), categoria)) {
                return t;
            }
        }
        throw new TarefaNaoEncontradaException(
                "Tarefa '" + descricao + "' da categoria '" + categoria + "' não encontrada."
        );
    }

    @Override
    public List<Tarefa> pesquisarTarefasPorCategoria(String categoria) {
        List<Tarefa> resultado = new ArrayList<>();
        for (Tarefa t : this.tarefas) {
            if (t.getCategoria() != null && t.getCategoria().equalsIgnoreCase(categoria)) {
                resultado.add(t);
            }
        }
        return resultado;
    }

    @Override
    public void removerTarefa(String descricao, String categoria) throws TarefaNaoEncontradaException {
        Tarefa alvo = new Tarefa(descricao, categoria, 0);
        boolean removida = this.tarefas.remove(alvo);
        if (!removida) {
            throw new TarefaNaoEncontradaException(
                    "Tarefa '" + descricao + "' da categoria '" + categoria + "' não encontrada."
            );
        }
    }

    private boolean iguaisComSeguranca(String a, String b) {
        return a == null ? b == null : a.equals(b);
    }
}
