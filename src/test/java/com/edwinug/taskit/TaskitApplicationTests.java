package com.edwinug.taskit;

import com.edwinug.taskit.dto.CreateTaskRequest;
import com.edwinug.taskit.model.Task;
import com.edwinug.taskit.model.TaskPriority;
import com.edwinug.taskit.model.TaskStatus;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class TaskitApplicationTests {

	@Test
	void whenCreatingNewTaskThenStatusShouldBeTODO(){
		Task task = new Task("Learn Springboot", "lookup springboot roadmap", TaskPriority.HIGH);
		assertEquals(TaskStatus.TODO, task.getTaskStatus());
	}

	@Test
	void whenCreatingTaskFromDTO_thenTitleAndStatusShouldMatch(){
		CreateTaskRequest request = new CreateTaskRequest("Fix Login bug", "Button is broken",TaskPriority.HIGH);
		Task task = new Task(request.getTitle(), request.getDescription(), request.getTaskPriority());
		assertEquals("Fix Login bug", task.getTitle());
		assertEquals(TaskStatus.TODO, task.getTaskStatus());
	}
}