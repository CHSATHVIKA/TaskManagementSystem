package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Task;
import com.example.demo.repository.TaskRepository;
import com.example.demo.entity.*;

@Service
public class TaskService {
   private TaskRepository repo;
   
   public TaskService (TaskRepository repo) {
	   this.repo=repo;   
   }
  public Task createTask(Task t) {
	  return repo.save(t);
  }
  public List<Task> getAll(){
	  return repo.findAll();
  }
  public Task getById(Long id) {
	  return repo.findById(id).orElse(null);
  }
  
  public Task update(Long id,Task t) {
	  Task exist=repo.findById(id).orElse(null);
	  if(exist!=null) {
		  exist.setEmail(t.getEmail());
		  exist.setEnddate(t.getEnddate());
		  exist.setStdate(t.getStdate());
		  exist.setName(t.getName());
		  exist.setPriority(t.getPriority());
		  exist.setStatus(t.getStatus());
		  exist.setTitle(t.getTitle());
		  return repo.save(exist);	   }
	  return null;  }
  public boolean delete(Long id) {
	  Task exist=repo.findById(id).orElse(null);
	  if(exist!=null) {
		  repo.delete(exist);
		  return true;  }
	  return false;  } 
  public List<Task> getByStatus(Status status){
	  return repo.findAll()
.stream().filter(t->(t.getStatus()==status)).toList();  }
  public List<Task> getByPriority(Priority priority){
	  return repo.findAll()
.stream().filter(t->(t.getPriority()==priority)).toList();  }
  public List<Task> dueTasks(LocalDate date){
	  LocalDate today= LocalDate.now();
	  return repo.findAll().stream().filter(t->(t.getEnddate()==today)).toList();
	  }
  public List<Task> getOverdueTasks() {
	    LocalDate today = LocalDate.now();
	    return repo.findAll().stream()
	               .filter(t -> t.getEnddate().isBefore(today) && t.getStatus() != Status.COMPLETED)
	               .toList();
	}
   
}
