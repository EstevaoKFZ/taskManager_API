package com.estevao.taskmaneger.controller;

import com.estevao.taskmaneger.dto.TaskRequestDTO;
import com.estevao.taskmaneger.dto.TaskResponseDTO;
import com.estevao.taskmaneger.model.Task;
import com.estevao.taskmaneger.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<TaskResponseDTO> criar(
            @Valid @RequestBody TaskRequestDTO dto) {

        TaskResponseDTO response = taskService.salvar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // READ - listar todas
    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> listar() {
        return ResponseEntity.ok(taskService.listarTodas());
    }

    // READ - paginado
    @GetMapping("/paginado")
    public ResponseEntity<Page<TaskResponseDTO>> listarPaginado(
            @PageableDefault(size = 5, sort = "id") Pageable pageable) {

        return ResponseEntity.ok(taskService.listarPaginado(pageable));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequestDTO dto) {

        TaskResponseDTO response = taskService.atualizar(id, dto);
        return ResponseEntity.ok(response);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        taskService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.buscarPorId(id));
    }
}

