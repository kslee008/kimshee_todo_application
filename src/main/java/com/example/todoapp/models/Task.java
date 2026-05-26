package com.example.todoapp.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //private String task;
    //private boolean completed;

    @Column(unique=true)
    @NotEmpty(message = "task cannot be blank.")
    // @NotBlank annotation must be applied on String field only
    private String task;

    @Column
    @NotNull(message = "task status cannot be blank")
    private Boolean completed;
    // use Boolean : default value is null
    // boolean: default value is false

    // FIX: Required default constructor for JPA
    public Task() {
    }

    public Task(String task, boolean completed) {
        this.task = task;
        this.completed = completed;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
