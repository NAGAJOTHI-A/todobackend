package com.example.jsp.todoapp.controller;



import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.jsp.todoapp.entity.Todoapp;
import com.example.jsp.todoapp.service.TodoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@CrossOrigin(origins ={"http://localhost:5173","https://todofrontend-pink-five.vercel.app"})
@RestController
@RequestMapping("/api/todos")

public class TodoController {

	private final TodoService todoService;
	
	public TodoController(TodoService todoService)
	{
		this.todoService=todoService;
	}
	
	@GetMapping
	public ResponseEntity<List<Todoapp>> getAllTodos(@RequestParam(defaultValue = "all") String filter,
			@RequestParam(required = false) String keyword) {
		List<Todoapp> todos=(keyword!=null && !keyword.isBlank())
				? todoService.searchTodos(keyword) : todoService.getTodosByStatus(filter);
		
		
		return ResponseEntity.ok(todos);
	}
	
	@GetMapping("/stats")
	public ResponseEntity<Map<String,Long>> getStats()
	{
		Map<String,Long> stats=Map.of("total",todoService.countTotal(),
				"active",todoService.countActive(),
				"completed",todoService.countCompleted(),
				"highPriority",todoService.countHighPriority()
				);
		return ResponseEntity.ok(stats);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Todoapp> getTodoById(@PathVariable Long id){
		
		return ResponseEntity.ok(todoService.getTodoappById(id));
	}
	
	@PostMapping
	public ResponseEntity<Todoapp> createTodo(@Valid @RequestBody Todoapp todo)
	{
		Todoapp saved=todoService.saveTodo(todo);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
		
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<Todoapp> updateTodo(@PathVariable Long id,
			@Valid @RequestBody Todoapp todoapp) {
		
		Todoapp updated=todoService.updateTodoapp(id, todoapp);
		
		return ResponseEntity.ok(updated);
		
	}
	
	@PatchMapping("/{id}/toggle")
	public ResponseEntity<Todoapp> toggeComplete(@PathVariable Long id)
	{
		return ResponseEntity.ok(todoService.toggleComplete(id));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String,String>> deleteTodo(@PathVariable Long id) {
		
		todoService.deleteTodoapp(id);
		return ResponseEntity.ok(Map.of("message","Todo Deleted Successfully"));
	}
}
