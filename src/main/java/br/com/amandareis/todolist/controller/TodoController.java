package br.com.amandareis.todolist.controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.amandareis.todolist.entity.Todo;
import br.com.amandareis.todolist.service.TodoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/todos")
@Tag(name = "Todos", description = "Gerenciamento de Tarefas")
public class TodoController {
    private TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping
    @Operation(summary = "Criar nova tarefa", description = "Cria uma nova tarefa e retorna a lista atualizada")
    List<Todo>create(@RequestBody @Valid Todo todo) {
     return todoService.create(todo);
    }
    
    @GetMapping
    @Operation(summary = "Listar tarefas", description = "Retorna todas as tarefas ordenadas por prioridade e nome")
    List<Todo>list() {
        return todoService.list();
    }
    
    @PutMapping
    @Operation(summary = "Atualizar tarefa", description = "Atualiza uma tarefa existente e retorna a lista atualizada")
    List<Todo>update(@RequestBody @Valid Todo todo) {
        return todoService.update(todo);
    }
   
    @DeleteMapping("{id}")
    @Operation(summary = "Deletar tarefa", description = "Deleta uma tarefa pelo ID e retorna a lista atualizada")
    List<Todo>delete(@PathVariable("id") Long id) {
        return todoService.delete(id);
    }
}
