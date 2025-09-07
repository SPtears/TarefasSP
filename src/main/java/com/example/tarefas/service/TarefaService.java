package com.example.tarefas.service;

import com.example.tarefas.model.Tarefa;
import com.example.tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository repository;

    // Criar nova tarefa
    public Tarefa criarTarefa(Tarefa tarefa) {
        return repository.save(tarefa);
    }

    // Listar todas as tarefas
    public List<Tarefa> listarTarefas() {
        return repository.findAll();
    }

    // Buscar tarefa por ID
    public Tarefa buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
    }

    // Atualizar tarefa existente
    public Tarefa atualizarTarefa(Long id, Tarefa tarefaAtualizada) {
        Tarefa tarefa = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));

        if (tarefaAtualizada.getNome() != null)
            tarefa.setNome(tarefaAtualizada.getNome());

        if (tarefaAtualizada.getDataEntrega() != null)
            tarefa.setDataEntrega(tarefaAtualizada.getDataEntrega());

        if (tarefaAtualizada.getResponsavel() != null)
            tarefa.setResponsavel(tarefaAtualizada.getResponsavel());

        return repository.save(tarefa);
    }

    // Remover tarefa
    public void removerTarefa(Long id) {
        repository.deleteById(id);
    }
}
