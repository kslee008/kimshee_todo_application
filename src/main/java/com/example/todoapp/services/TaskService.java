package com.example.todoapp.services;

import com.example.todoapp.exception.DuplicateTaskNameException;
import com.example.todoapp.models.Task;
import com.example.todoapp.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    public Task createNewTask(Task task)
            throws DuplicateTaskNameException {

        String taskName = task.getTask().trim();

        // Case-insensitive duplicate protection
        boolean taskExists = taskRepository.findAll()
                .stream()
                .anyMatch(t -> t.getTask().equalsIgnoreCase(taskName));

        if (taskExists) {
            throw new DuplicateTaskNameException();
        }

        task.setTask(taskName);

        return taskRepository.save(task);
    }

    public List<Task> getAllTask() {
        return taskRepository.findAll();

    }

    public Task findTaskById(Long id) {
        return taskRepository.findById(id).orElse(null); // Recommended over getById
    }

    public List<Task> findAllCompletedTask() {
        return taskRepository.findByCompletedTrue();
    }

    public List<Task> findAllInCompleteTask() {
        return taskRepository.findByCompletedFalse();
    }

    public Optional<Task> getTask(Long id) {
        return taskRepository.findById(id);
    }

    // FIX: Changed signature from Task to Long
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public Task updateTask(Long id, Task updatedTask) {

        Task existingTask = taskRepository.findById(id).orElse(null);

        if (existingTask == null) {
            return null;
        }

        existingTask.setTask(updatedTask.getTask());
        existingTask.setCompleted(updatedTask.isCompleted());

        return taskRepository.save(existingTask);
    }


}
