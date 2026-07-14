package com.example.Todo;
import jakarta.persistence.Id;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class Todoservice{
    private final TodoRepository repository;
    public Todoservice(TodoRepository repository) {
        this.repository = repository;
    }
    // Get all tasks
    public List<Todo> getAllTask() {
        return repository.findAll();
    }
    // Get task by id
    public Todo getTaskById(Long id) {
        return repository.findById(id).orElse(null);
    }
    // Add task
    public Todo saveTask(Todo todo) {
        return repository.save(todo);
    }
    // Update task
    public Todo updateTask(Long id, Todo todo) {

        Todo existing = repository.findById(id).orElse(null);

        if (existing != null) {

            existing.setTask(todo.getTask());
            existing.setCompleted(todo.isCompleted());

            return repository.save(existing);
        }

        return null;
    }
    // Delete task
    public String deleteTask(Long id) {

        if (repository.existsById(id)) {

            repository.deleteById(id);

            return "Task deleted successfully";
        }

        return "Task not found";
    }
}