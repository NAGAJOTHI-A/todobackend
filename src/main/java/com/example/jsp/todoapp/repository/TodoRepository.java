package com.example.jsp.todoapp.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.jsp.todoapp.entity.Todoapp;

@Repository
public interface TodoRepository extends JpaRepository<Todoapp, Long>{

	List<Todoapp> findByCompleted(boolean completed);
	
	List<Todoapp> findByCompletedOrderByCreatedAtDesc(boolean completed);
	
	List<Todoapp> findAllByOrderByCreatedAtDesc();
	
	@Query("SELECT t FROM Todoapp t WHERE "+
	"LOWER(t.title) LIKE LOWER(CONCAT('%',:keyword,'%')) OR "+
	"LOWER(t.description) LIKE LOWER(CONCAT('%',:keyword,'%')) "+
	"ORDER BY t.createdAt DESC")
	List<Todoapp> searchByKeyword(@Param("keyword") String keyword);
	
	long countByCompleted(boolean completed);
	long countByPriorityAndCompleted(Todoapp.Priority priority,boolean completed);
	
	List<Todoapp> findByDueDateBeforeAndCompletedFalse(LocalDate Date);
	
}
