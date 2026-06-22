package com.example.jsp.todoapp.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="todos")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Todoapp {
 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message="Title is Required")
	@Size(max=200,message="Title must be 200 Characters or less")
	@Column(nullable = false,length=200)
	private String title;
	
	
	@Size(max=1000,message="Description must be 1000 characters or less")
	@Column(length=1000)
	private String description;
	
	
	@Enumerated(EnumType.STRING)
	@Column(length=10)
	private Priority priority=Priority.MEDIUM;
	
	@Column(columnDefinition = "BOOLEAN DEFAULT FALSE")
	private boolean completed=false;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name="due_date")
	private LocalDate dueDate;
	
	@Column(name="created_at",nullable = false,updatable = false)
	private LocalDateTime createdAt;
	
	@Column(name="updated_at")
	private LocalDateTime updatedAt;
	
	@PrePersist
	protected void onCreate() {
		this.createdAt=LocalDateTime.now();
		this.updatedAt=LocalDateTime.now();}
	
	@PreUpdate
	protected void onUpdate() 
	{
		this.updatedAt=LocalDateTime.now();
	}
	
	public enum Priority
	{
		LOW,MEDIUM,HIGH
	}
}
