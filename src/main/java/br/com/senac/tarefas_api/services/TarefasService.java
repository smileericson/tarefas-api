package br.com.senac.tarefas_api.services;

import br.com.senac.tarefas_api.dtos.TarefasFiltroDTO;
import br.com.senac.tarefas_api.dtos.TarefasRequestDTO;
import br.com.senac.tarefas_api.entidades.Tarefas;
import br.com.senac.tarefas_api.repositorios.TarefasRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefasService {

    private TarefasRepositorio tarefasRepositorio;

    public TarefasService(TarefasRepositorio tarefasRepositorio) {
        this.tarefasRepositorio = tarefasRepositorio;
    }

    public List<Tarefas> listar(TarefasFiltroDTO filtro) {
        if (filtro.getNome() != null) {
            return tarefasRepositorio.findByNomeContaining(filtro.getNome());
        }
        if (filtro.getDataInicio() != null) {
            return tarefasRepositorio.findByDataInicio(filtro.getDataInicio());
        }
        return tarefasRepositorio.findAll();
    }

    public Tarefas criar(TarefasRequestDTO tarefa) {
        Tarefas tarefas =
                this.tarefasRequestDTOParaTarefas(tarefa);
        return tarefasRepositorio.save(tarefas);
    }

    public Tarefas atualizar(
            Long id,
            TarefasRequestDTO tarefas) {
        if (tarefasRepositorio.existsById(id)) {
            Tarefas tarefa =
                    this.tarefasRequestDTOParaTarefas(tarefas);
            tarefa.setId(id);
        }
        throw new RuntimeException("Tarefa não encontrada");
    }
    public void deletar(Long id) {
        if (tarefasRepositorio.existsById(id)) {
            tarefasRepositorio.deleteById(id);
            return;
        }
        throw new RuntimeException("Tarefa não encontrada");
    }
    public Tarefas ListarById(Long id) {
        Optional<Tarefas> tarefas = tarefasRepositorio.findById(id);
        if (tarefas.isPresent()) {
            return tarefas.get();
        }
        throw new RuntimeException("Tarefa não encontrada");
    }



    private Tarefas tarefasRequestDTOParaTarefas(TarefasRequestDTO entrada) {
        Tarefas saida = new Tarefas();
        saida.setNome(entrada.getNome());
        saida.setDescricao(entrada.getDescricao());
        saida.setDataInicio(entrada.getDataInicio());
        saida.setDataFinal(entrada.getDataFinal());
        saida.setAutor(entrada.getAutor());
        return saida;

    }

}