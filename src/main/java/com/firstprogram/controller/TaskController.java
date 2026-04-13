package com.firstprogram.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.firstprogram.entity.Task;
import com.firstprogram.service.TaskService;

@RestController
@CrossOrigin("*")
public class TaskController {

	@Autowired
	private TaskService service;
	
	@GetMapping("/tasks")
	public List<Task> viewHome() {
		
		return service.getAllTask();
		}
	@PostMapping("/tasks")
	public Task addTask(@RequestBody Task task) {
		
		return service.savetask(task);
	}
	
    @DeleteMapping("/tasks/{id}")
	public void deletetask(@PathVariable Long id ) {
		service.deleteTask(id);
	}
	
	@PutMapping("/{id}/complete")
	public Task completeTask(@PathVariable Long id) {
		Task task =service.getTask(id);
		task.setCompleted(true);
		return service.savetask(task);
	}
	
	
	
	
}
