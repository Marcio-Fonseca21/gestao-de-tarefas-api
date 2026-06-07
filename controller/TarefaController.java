package gestao_de_tarefas.controller;

import gestao_de_tarefas.entity.Tarefa;
import gestao_de_tarefas.enumm.Prioridade;
import gestao_de_tarefas.enumm.Status;
import gestao_de_tarefas.service.TarefaService;
import gestao_de_tarefas.tarefaDTO.TarefaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefa")
public class TarefaController {

@Autowired
   private TarefaService tarefaService;

    @PostMapping(
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public Tarefa criar(@RequestBody Tarefa tarefa){
       return tarefaService.criarTarefa(tarefa);
    }

    @GetMapping(
            produces =  MediaType.APPLICATION_JSON_VALUE
    )
    public List<TarefaDTO> listar(){
    return tarefaService.listarTarefa();
    }


    @GetMapping(value = "/listarPorId/{id}",
    produces = MediaType.APPLICATION_JSON_VALUE)
    public Tarefa listarPorId(@PathVariable("id") Long id){
        return tarefaService.listarTarefaPorId(id);
    }

    @PutMapping(value = "/actualizar",
            produces =  MediaType.APPLICATION_JSON_VALUE,
            consumes =  MediaType.APPLICATION_JSON_VALUE
    )
    public Tarefa actualizarTarefa(@RequestBody Tarefa tarefa){
        return tarefaService.actualizarTarefa(tarefa);
    }

    @PostMapping(value = "/{id}")
    public void apagarTarefa(@PathVariable Long id){
         tarefaService.apagarTarefa(id);
    }

    @GetMapping(value = "/status/{status}",
                produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Tarefa> listarTarefasPorStaus(@PathVariable("status") Status status){
        System.out.println(status);
        return tarefaService.listarTarefaPorStatus(status);
    }

    @GetMapping(value = "/prioridade/{prioridade}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Tarefa> listarTarefasPorPrioridade(@PathVariable("prioridade") Prioridade prioridade){
        return tarefaService.listarTarefaPorPrioridade(prioridade);
    }
}
