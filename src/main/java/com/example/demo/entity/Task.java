package com.example.demo.entity;

import java.time.LocalDate;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.example.demo.entity.Status;
import com.example.demo.entity.Priority;


@Entity
@Table(name="task")
public class Task {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false)
	@NotBlank
	@Size(max=50 , min=4)
	private String title;
	
	
	@NotBlank
	@Column(nullable=false)
	@Size(max=50 , min=2)
	private String name;
	
	@NotBlank
	@Email
	@Column(nullable=false , unique=true)
	private String email;
	
	@FutureOrPresent
	@NotNull
	@Column(nullable=false)
	private LocalDate stdate;
	
	
	@Future
	@NotNull
	@Column(nullable=false)
	private LocalDate enddate;
	
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	@NotNull
	private Status status;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	@NotNull
	private Priority priority;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getStdate() {
		return stdate;
	}

	public void setStdate(LocalDate stdate) {
		this.stdate = stdate;
	}

	public LocalDate getEnddate() {
		return enddate;
	}

	public void setEnddate(LocalDate enddate) {
		this.enddate = enddate;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public Priority getPriority() {
		return priority;
	}

	public void setPriority(Priority priority) {
		this.priority = priority;
	}
	
	
	
	

}
