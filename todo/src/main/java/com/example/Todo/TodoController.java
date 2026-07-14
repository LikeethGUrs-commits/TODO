package com.example.Todo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class TodoController {

    @Autowired
    private Todoservice service;


    @GetMapping("/fetchall")
    public List<Todo> getAllTask(){
        return service.getAllTask();
    }


    @GetMapping("/fetch/{id}")
    public Todo getTaskById(@PathVariable Long id){
        return service.getTaskById(id);
    }


    @PostMapping("/new")
    public Todo saveTask(@RequestBody Todo todo){
        return service.saveTask(todo);
    }


    @PutMapping("/update/{id}")
    public Todo updateTask(@PathVariable Long id,
                           @RequestBody Todo todo){
        return service.updateTask(id, todo);
    }


    @DeleteMapping("/remove/{id}")
    public String deleteTask(@PathVariable Long id){
        return service.deleteTask(id);
    }
}