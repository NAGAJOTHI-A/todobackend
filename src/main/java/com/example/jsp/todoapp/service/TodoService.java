package com.example.jsp.todoapp.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.jsp.todoapp.entity.Todoapp;
import com.example.jsp.todoapp.repository.TodoRepository;


@Service

public class TodoService {

	private final TodoRepository todoRepository;
	
	public TodoService(TodoRepository todoRepository) {
		this.todoRepository=todoRepository;
	}
	

	public List<Todoapp> getAllTodos()
	{
		return todoRepository.findAllByOrderByCreatedAtDesc();
	}
	
	
	public List<Todoapp> getTodosByStatus(String filter)
	{
		return switch (filter) {
		case "active" -> todoRepository.findByCompletedOrderByCreatedAtDesc(false);
		case "completed" -> todoRepository.findByCompletedOrderByCreatedAtDesc(true);
		default -> todoRepository.findAllByOrderByCreatedAtDesc();
		};
	}
	
	
	public Todoapp getTodoappById(Long id) {
		return todoRepository.findById(id).orElseThrow(
				() -> new RuntimeException("Todo not found with id: "+id));
	}
	
	
	public List<Todoapp> searchTodos(String keyword)
	{
		if(keyword == null || keyword.trim().isEmpty()) {
			return getAllTodos();
		}	
		return todoRepository.searchByKeyword(keyword.trim());
	}
	
	@Transactional
	public Todoapp saveTodo(Todoapp todo) {
		return todoRepository.save(todo);
	}
	
	@Transactional
	public Todoapp updateTodoapp(Long id,Todoapp updated) {
		 Todoapp existing=getTodoappById(id);
		 
		 existing.setTitle(updated.getTitle());
		 existing.setDescription(updated.getDescription());
		 existing.setPriority(updated.getPriority());
		 existing.setDueDate(updated.getDueDate());
		 existing.setCompleted(updated.isCompleted());
		 
		return todoRepository.save(existing);
	}

	
	@Transactional
	public void deleteTodoapp(Long id) {
		getTodoappById(id);
		todoRepository.deleteById(id);
	}
	
	@Transactional
	public Todoapp toggleComplete(Long id) {
		Todoapp todo=getTodoappById(id);
		todo.setCompleted(!todo.isCompleted());
		return todoRepository.save(todo);
	}
	
	
	public long countTotal() {
		return todoRepository.count();
	}
	
	
	public long countActive() {
		return todoRepository.countByCompleted(false);
	}
	
	
	public long countCompleted() {
		return todoRepository.countByCompleted(true);
	}
	
	
	public long countHighPriority() {
		return todoRepository.countByPriorityAndCompleted(Todoapp.Priority.HIGH, false);
	}
	
	   
}

