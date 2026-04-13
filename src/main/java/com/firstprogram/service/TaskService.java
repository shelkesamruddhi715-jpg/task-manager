package com.firstprogram.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.firstprogram.entity.Task;
import com.firstprogram.repository.Taskrepository;

@Service
public class TaskService {

	@Autowired
	private Taskrepository repo;
	
	public List<Task> getAllTask(){
		return repo.findAll();
	}
	
	
	public Task savetask(Task task) {
		
		return repo.save(task);
	}
	public void deleteTask(Long id) {
		repo.deleteById(id);
	}
	
	public Task getTask(Long id) {
		return repo.findById(id).orElse(null);
	}
	
	
	
	
	
	
}
