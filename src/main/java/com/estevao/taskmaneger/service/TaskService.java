package com.estevao.taskmaneger.service;

import com.estevao.taskmaneger.dto.TaskRequestDTO;
import com.estevao.taskmaneger.dto.TaskResponseDTO;
import com.estevao.taskmaneger.exception.ResourceNotFoundException;
import com.estevao.taskmaneger.model.Task;
import com.estevao.taskmaneger.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // CREATE
    public TaskResponseDTO salvar(TaskRequestDTO dto) {
        Task task = new Task();
        task.setTitulo(dto.getTitulo());
        task.setDescricao(dto.getDescricao());
        task.setConcluida(dto.isConcluida());

        Task saved = taskRepository.save(task);
        return mapToResponseDTO(saved);
    }

    // READ - listar todas
    public List<TaskResponseDTO> listarTodas() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // READ - paginado
    public Page<TaskResponseDTO> listarPaginado(Pageable pageable) {
        return taskRepository.findAll(pageable)
                .map(this::mapToResponseDTO);
    }

    // READ - buscar por ID
    public TaskResponseDTO buscarPorId(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task não encontrada"));
        return mapToResponseDTO(task);
    }

    // UPDATE
    public TaskResponseDTO atualizar(Long id, TaskRequestDTO dto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task não encontrada"));

        task.setTitulo(dto.getTitulo());
        task.setDescricao(dto.getDescricao());
        task.setConcluida(dto.isConcluida());

        Task updated = taskRepository.save(task);
        return mapToResponseDTO(updated);
    }

    // DELETE
    public void deletar(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task não encontrada"));
        taskRepository.delete(task);
    }

    // MAPPER
    private TaskResponseDTO mapToResponseDTO(Task task) {
        return new TaskResponseDTO(
                task.getId(),
                task.getTitulo(),
                task.getDescricao(),
                task.isConcluida()
        );
    }
}
