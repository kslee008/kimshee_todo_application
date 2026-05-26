package com.example.todoapp.exception;

public class TaskNotFoundException extends RuntimeException{

    public TaskNotFoundException() {
        super("No task(s) found");
    }
}
