package com.example.todoapp.controllers;

import com.example.todoapp.models.Task;
import com.example.todoapp.repositories.TaskRepository;
import com.example.todoapp.services.TaskService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc(addFilters = false)
class TaskControllerTest {


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskService taskService;

    @Autowired
    private ObjectMapper objectMapper;

    private Task task1, task2;
    private List<Task> taskList = new ArrayList<>();

    private static final String API_ENDPOINT = "/api/v1/tasks";

    @BeforeEach
    void setUp() {
        taskRepository.deleteAll();

        task1 = new Task();
        task1.setTask("Learn Spring Boot");
        task1.setCompleted(false);

        task2 = new Task();
        task2.setTask("Write Unit Tests");
        task2.setCompleted(true);

        taskList.add(task1);
        taskList.add(task2);
    }

    @AfterEach
    void tearDown() {
        taskRepository.deleteAll();
    }

    @Test
    @DisplayName("**JUNIT test: get all task **")
    void getAllTasks() throws Exception {

        taskRepository.saveAll(taskList);

        ResultActions resultActions = mockMvc.perform(
                get(API_ENDPOINT + "/")
        );

        resultActions.andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.size()").value(taskList.size()));
    }

    @Test
    @DisplayName("**JUNIT test: get completed tasks**")
    void getAllCompletedTasks() throws Exception {

        taskRepository.saveAll(taskList);

        ResultActions resultActions = mockMvc.perform(
                get(API_ENDPOINT + "/completed")
        );

        resultActions.andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$[0].completed").value(true));
    }


    @Test
    @DisplayName("**JUNIT test: get incomplete tasks**")
    void getAllIncompleteTasks() throws Exception {

        taskRepository.saveAll(taskList);

        ResultActions resultActions = mockMvc.perform(
                get(API_ENDPOINT + "/incomplete")
        );

        resultActions.andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$[0].completed").value(false));
    }

    @Test
    @DisplayName("**JUNIT test: add task via TaskController**")
    void createTask() throws Exception {

        String requestBody = objectMapper.writeValueAsString(task1);

        ResultActions resultActions = mockMvc.perform(
                post(API_ENDPOINT + "/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody)
        );

        resultActions.andExpect(status().isCreated())
                .andDo(print())
                .andExpect(jsonPath("$.task").value(task1.getTask()))
                .andExpect(jsonPath("$.completed").value(task1.isCompleted()));
    }


    @Test
    @DisplayName("**JUNIT test: update task**")
    void updateTask() throws Exception {

        taskRepository.save(task1);

        Task updatedTask = taskRepository.findById(task1.getId()).get();
        updatedTask.setTask("Updated Task Name");
        updatedTask.setCompleted(true);

        String requestBody = objectMapper.writeValueAsString(updatedTask);

        ResultActions resultActions = mockMvc.perform(
                put(API_ENDPOINT + "/{id}", task1.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody)
        );

        resultActions.andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.task").value("Updated Task Name"))
                .andExpect(jsonPath("$.completed").value(true));
    }

    @Test
    @DisplayName("**JUNIT test: delete task by ID**")
    void deleteTask() throws Exception {

        taskRepository.save(task2);

        ResultActions resultActions = mockMvc.perform(
                delete(API_ENDPOINT + "/{id}", task2.getId())
        );

        resultActions.andExpect(status().isOk())
                .andDo(print())
                .andExpect(content().string("Task is deleted successfully."));
    }
}