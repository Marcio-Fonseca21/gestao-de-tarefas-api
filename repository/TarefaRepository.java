package gestao_de_tarefas.repository;

import gestao_de_tarefas.entity.Tarefa;
import gestao_de_tarefas.enumm.Prioridade;
import gestao_de_tarefas.enumm.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

    List<Tarefa> findByStatus(Status status);

    List<Tarefa> findByPrioridade(Prioridade prioridade);


}
