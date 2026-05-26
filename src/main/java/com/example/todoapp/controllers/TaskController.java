package com.example.todoapp.controllers;

import com.example.todoapp.exception.DuplicateTaskNameException;
import com.example.todoapp.exception.TaskNotFoundException;
import com.example.todoapp.models.Task;
import com.example.todoapp.services.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController // Changed from @Controller since returning JSON/ResponseEntities
@RequestMapping("/api/v1/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/")
    public ResponseEntity<List<Task>> getAllTasks() {
        List<Task> result = taskService.getAllTask();

        if(result.isEmpty()) {
            throw new TaskNotFoundException();
        }

        return new ResponseEntity<>(result, HttpStatus.OK);

    }

    @GetMapping("/completed")
    public ResponseEntity<Object> getAllCompletedTasks() {

        List<Task> result = taskService.findAllCompletedTask();

        if(result.isEmpty()) {
            throw new TaskNotFoundException();
        }

        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/incomplete")
    public ResponseEntity<Object> getAllIncompleteTasks() {

        List<Task> result = taskService.findAllInCompleteTask();

        if(result.isEmpty()) {
            throw new TaskNotFoundException();
        }

        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("/")

    public ResponseEntity<Object> createTask(@Valid @RequestBody Task task) throws DuplicateTaskNameException {

        Task savedTask = taskService.createNewTask(task);

        return new ResponseEntity<>(savedTask, HttpStatus.CREATED);
    }


    @PutMapping("/{id}")

    public ResponseEntity<Object> updateTask(@PathVariable Long id, @Valid @RequestBody Task task) {

        taskService.getTask(id).orElseThrow(() -> new TaskNotFoundException());
        Task updatedTask = taskService.updateTask(id, task);

        return new ResponseEntity<>(updatedTask, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")

    public ResponseEntity<Object> deleteTask(@PathVariable Long id) {

        taskService.getTask(id).orElseThrow(() -> new TaskNotFoundException());

        taskService.deleteTask(id);

        return new ResponseEntity<>("Task is deleted successfully.", HttpStatus.OK);
    }


}
