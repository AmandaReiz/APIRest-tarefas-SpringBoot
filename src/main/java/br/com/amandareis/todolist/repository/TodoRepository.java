package br.com.amandareis.todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.amandareis.todolist.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    
}
