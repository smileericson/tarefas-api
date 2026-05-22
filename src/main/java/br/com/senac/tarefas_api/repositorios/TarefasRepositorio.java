package br.com.senac.tarefas_api.repositorios;

import br.com.senac.tarefas_api.entidades.Tarefas;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TarefasRepositorio extends JpaRepository<Tarefas, Long> {
    List<Tarefas> findByDataInicio(LocalDate dataInicio);
    List<Tarefas> findByNomeContaining(String nome);

}
