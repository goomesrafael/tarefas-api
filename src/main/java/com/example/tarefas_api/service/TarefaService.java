package com.example.tarefas_api.service;

import com.example.tarefas_api.model.Tarefa;
import com.example.tarefas_api.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository repo;

    public TarefaService(TarefaRepository repo) {
        this.repo = repo;
    }

    public List<Tarefa> listar() {
        return repo.findAll();
    }

    public Tarefa buscarPorId(Long id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
    }

    public Tarefa criar(Tarefa t) {
        return repo.save(t);
    }

    public Tarefa atualizar(Long id, Tarefa dados) {
        Tarefa existente = buscarPorId(id);
        existente.setNome(dados.getNome());
        existente.setDataEntrega(dados.getDataEntrega());
        existente.setResponsavel(dados.getResponsavel());
        return repo.save(existente);
    }

    public void remover(Long id) {
        repo.delete(buscarPorId(id));
    }
}
