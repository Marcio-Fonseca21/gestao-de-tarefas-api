package gestao_de_tarefas.service;

import api_de_mensagem.exception.InvalidMessageException;
import gestao_de_tarefas.entity.Tarefa;
import gestao_de_tarefas.enumm.Prioridade;
import gestao_de_tarefas.enumm.Status;
import gestao_de_tarefas.exceptions.InvalidTaskStatusException;
import gestao_de_tarefas.exceptions.ResourceNotFound;
import gestao_de_tarefas.repository.TarefaRepository;
import gestao_de_tarefas.tarefaDTO.TarefaDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static gestao_de_tarefas.mapper.ObjectMapper.parseObject;

@Service
public class TarefaService {

    Logger log = LoggerFactory.getLogger(Tarefa.class.getName());

    @Autowired
    TarefaRepository repository;

    public Tarefa criarTarefa (Tarefa tarefa){
        log.info("Criando Tarefa...");
        if (tarefa.getPrioridade() == null || tarefa.getTitulo() == null || tarefa.getStatus() == null){
            throw new InvalidMessageException("Campos obrigatorios em falta");
        }
        return repository.save(tarefa);
    }

    public List<TarefaDTO> listarTarefa(){
        log.info("Listando todas as Tarefas...");
        return repository.findAll()
                .stream()
                .map(tarefa -> parseObject(tarefa, TarefaDTO.class))
                .toList();
    }

    public Tarefa listarTarefaPorId(Long id){
        log.info("Listando tarefa por ID..." + id);
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Tarefa não encontrada"));
    }

    public Tarefa actualizarTarefa(Tarefa tarefa){
        log.info("Actualizando tarefa... " + tarefa.getId());
         Tarefa entity = repository.findById(tarefa.getId())
                .orElseThrow(() -> new ResourceNotFound("Tarefa não encontrada"));

         entity.setTitulo(tarefa.getTitulo());
         entity.setDescricao(tarefa.getDescricao());
         if (entity.getStatus() == Status.CONCLUIDO){//verificar
            throw new InvalidTaskStatusException("Status não pode ser alterado");
         }else{
             entity.setStatus(tarefa.getStatus());
         }
         entity.setPrioridade(tarefa.getPrioridade());

         return repository.save(entity);
    }

    public void apagarTarefa(Long id){
        log.info("Apagado tarefa... " + id);
         Tarefa entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Tarefa não encontrada"));

         repository.delete(entity);
    }

    public List<Tarefa> listarTarefaPorStatus(Status status){
        return repository.findByStatus(status);
    }

    public List<Tarefa> listarTarefaPorPrioridade(Prioridade prioridade){
        return repository.findByPrioridade(prioridade);
    }

}
