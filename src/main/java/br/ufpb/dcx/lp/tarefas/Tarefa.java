package br.ufpb.dcx.lp.tarefas;

import java.util.Objects;

public class Tarefa {
    private String descricao;
    private String categoria;
    private int tempoEmMinutos;
    private boolean concluida;

    public Tarefa() {
    }

    public Tarefa(String descricao, String categoria, int tempoEmMinutos) {
        this.descricao = descricao;
        this.categoria = categoria;
        this.tempoEmMinutos = tempoEmMinutos;
        this.concluida = false;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getTempoEmMinutos() {
        return tempoEmMinutos;
    }

    public void setTempoEmMinutos(int tempoEmMinutos) {
        this.tempoEmMinutos = tempoEmMinutos;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tarefa tarefa)) return false;
        return Objects.equals(descricao, tarefa.descricao)
                && Objects.equals(categoria, tarefa.categoria);
    }

    @Override
    public int hashCode() {
        return Objects.hash(descricao, categoria);
    }

    @Override
    public String toString() {
        return "Tarefa{descricao='" + descricao + "', categoria='" + categoria
                + "', tempoEmMinutos=" + tempoEmMinutos + ", concluida=" + concluida + "}";
    }
}
