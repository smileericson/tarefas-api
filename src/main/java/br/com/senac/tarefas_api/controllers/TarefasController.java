package br.com.senac.tarefas_api.controllers;

import br.com.senac.tarefas_api.dtos.TarefasFiltroDTO;
import br.com.senac.tarefas_api.dtos.TarefasRequestDTO;
import br.com.senac.tarefas_api.entidades.Tarefas;
import br.com.senac.tarefas_api.services.TarefasService;
import org.springframework.web.bind.annotation.*;
import java.util.List;


import java.time.LocalDate;


@RestController
@RequestMapping("/tarefas")
@CrossOrigin
public class TarefasController {

    private TarefasService tarefaService;

    public TarefasController(TarefasService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @GetMapping("/listar")
    public List<Tarefas> listar(

            @RequestParam(required = false)
            String nome,

            @RequestParam(required = false)
            LocalDate dataInicio

    ) {

        TarefasFiltroDTO filtro =
                new TarefasFiltroDTO(
                        nome,
                        null,
                        dataInicio,
                        null,
                        null
                );

        return tarefaService.listar(filtro);
    }

    @GetMapping("/listar/{id}")
    public Tarefas listarById(
            @PathVariable Long id
    ) {

        return tarefaService.ListarById(id);
    }

    @PostMapping("/criar")
    public Tarefas criar(
            @RequestBody TarefasRequestDTO tarefaDTO
    ) {

        return tarefaService.criar(tarefaDTO);
    }

    @PutMapping("/atualizar/{id}")
    public Tarefas atualizar(

            @PathVariable Long id,

            @RequestBody TarefasRequestDTO tarefaDTO

    ) {

        return tarefaService.atualizar(
                id,
                tarefaDTO
        );
    }

    @DeleteMapping("/deletar/{id}")
    public void deletar(
            @PathVariable Long id
    ) {

        tarefaService.deletar(id);
    }
}