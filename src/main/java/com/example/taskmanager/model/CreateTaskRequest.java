package com.example.taskmanager.model;

import lombok.Data;

@Data
public class CreateTaskRequest {
    private String title;
    private String description;
    private boolean completed;
}
