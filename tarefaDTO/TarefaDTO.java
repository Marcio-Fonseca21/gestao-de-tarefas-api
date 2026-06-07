package gestao_de_tarefas.tarefaDTO;

import gestao_de_tarefas.enumm.Prioridade;
import gestao_de_tarefas.enumm.Status;

public class TarefaDTO {

    private String titulo;

    private String descricao;

    private Status status;

    private Prioridade prioridade;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }
}
