package com.edwinug.taskit.service;

import com.edwinug.taskit.dto.CreateTaskRequest; // <-- 1. Import the DTO
import com.edwinug.taskit.model.Task;
import com.edwinug.taskit.model.TaskStatus;
import com.edwinug.taskit.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // 2. Accept the DTO and build the real Task entity!
    public Task createTask(CreateTaskRequest request) {
        Task task = new Task(
                request.getTitle(),
                request.getDescription(),
                request.getTaskPriority()
        );
        return taskRepository.save(task);
    }

    public Optional<Task> getTaskById(Long id){
        Optional optionalTask = taskRepository.findById(id);
        if(optionalTask.isPresent()){
            return optionalTask;
        } else {
            return Optional.empty();
        }
    }

    public Optional<Task> updateTaskStatus(Long id, TaskStatus newStatus) {
        Optional<Task> optionalTask = taskRepository.findById(id);
        if(optionalTask.isPresent()){
            Task existingTask = optionalTask.get();
            existingTask.setTaskStatus(newStatus);
            Task savedTask = taskRepository.save(existingTask);

            return Optional.of(savedTask);

        } else {
            return Optional.empty();
        }
    }

    public Boolean deleteTask(Long id){
        Optional<Task> optionalTask = taskRepository.findById(id);
        if(optionalTask.isPresent()){
            taskRepository.delete(optionalTask.get());
            return true;
        } else {
            return false;
        }
    }
}