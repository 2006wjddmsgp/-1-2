package com.example.todo.service;

import com.example.todo.Todo;
import com.example.todo.mapper.TodoMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoMapper todoMapper;

    public TodoService(TodoMapper todoMapper) {
        this.todoMapper = todoMapper;
    }

    public List<Todo> getTodos() {
        return todoMapper.findAll();
    }

    public Todo createTodo(Todo todo) {
        todo.setCompleted(false);
        todoMapper.insert(todo);
        return todoMapper.findById(todo.getId());
    }

    public Todo updateTodo(Long id, Todo todo) {
        todo.setId(id);
        todoMapper.update(todo);
        return todoMapper.findById(id);
    }

    public void deleteTodo(Long id) {
        todoMapper.delete(id);
    }
}