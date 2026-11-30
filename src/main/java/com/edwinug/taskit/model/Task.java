package com.edwinug.taskit.model;

import jakarta.persistence.*;
import org.springframework.web.servlet.tags.form.TextareaTag;

import java.time.LocalDateTime;

import static org.hibernate.engine.jdbc.Size.length;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 300)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus taskStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskPriority taskPriority;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Task() {
    }

    public Task(String title, String description, TaskPriority taskPriority){
        this.title = title;
        this.description = description;
        this.taskPriority = taskPriority;
        this.taskStatus = TaskStatus.TODO;
        this.createdAt = LocalDateTime.now();
    }

    public Task(String title, String description, TaskPriority taskPriority, TaskStatus taskStatus){
        this.title = title;
        this.description = description;
        this.taskPriority = taskPriority;
        this.taskStatus = TaskStatus.TODO;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {return id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}

    public TaskStatus getTaskStatus() {return taskStatus;}
    public void setTaskStatus(TaskStatus taskStatus) {this.taskStatus = taskStatus;}

    public TaskPriority getTaskPriority() {return taskPriority;}
    public void setTaskPriority(TaskPriority taskPriority) {this.taskPriority = taskPriority;}

    public LocalDateTime getCreatedAt() {return createdAt;}
}
