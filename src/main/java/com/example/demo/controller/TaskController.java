package com.example.demo.controller;
import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Priority;
import com.example.demo.entity.Status;
import com.example.demo.entity.Task;
import com.example.demo.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class TaskController {
     private TaskService service;
     public TaskController(TaskService service) {
    	 this.service=service;
     }
	    @PostMapping
		public Task create(@RequestBody Task t) {
			return service.createTask(t);
		}
	    
	    @PutMapping("/{id}")
	    public Task update(@PathVariable Long id, @RequestBody Task t) {
	    	return service.update(id, t);
	    }
		
	    @GetMapping
	    public List<Task> getAll(){
	    	return service.getAll();
	    	}
	    @GetMapping("/{id}")
	    public Task getById(@PathVariable Long id){
	    	return service.getById(id);
	    	}
	    
	    @DeleteMapping("/{id}")
	    public boolean delete(@PathVariable Long id) {
	        return service.delete(id);
	    }
	    @GetMapping("/status/{status}")
	    public List<Task> getByStatus(@PathVariable Status status) {
	        return service.getByStatus(status);
	    }
	    @GetMapping("/priority/{priority}")
	    public List<Task> getByPriority(@PathVariable Priority priority) {
	        return service.getByPriority(priority);
	    }

	    @GetMapping("/due")
	    public List<Task> due() {
	        return service.dueTasks(LocalDate.now());
	    }
	    @GetMapping("/overdue")
	    public List<Task> getOverdueTasks() {
	        return service.getOverdueTasks();
	    }
}
