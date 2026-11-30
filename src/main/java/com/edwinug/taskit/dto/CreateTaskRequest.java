package com.edwinug.taskit.dto;

import com.edwinug.taskit.model.TaskPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateTaskRequest {

    @NotBlank(message = "Title is required and cannot be empty")
    @Size(min = 3, max = 150, message = "Title must be between 3 and 150 characters")
    private String title;

    private String description;

    @NotNull(message = "Priority is required (LOW, MEDIUM, HIGH")
    private TaskPriority taskPriority;

    public CreateTaskRequest(){
    }

    public CreateTaskRequest(String title, String description, TaskPriority taskPriority){
        this.title = title;
        this.description = description;
        this.taskPriority = taskPriority;
    }

    // Getters and Setters


    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}

    public TaskPriority getTaskPriority() {return taskPriority;}
    public void setTaskPriority(TaskPriority taskPriority) {this.taskPriority = taskPriority;}
}
