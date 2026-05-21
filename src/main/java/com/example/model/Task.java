package com.example.model;

import org.springframework.data.jpa.repository.JpaRepository;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Task {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private String title;
public interface TaskRepository extends JpaRepository<Task,Long>{
	
}
public Object getStatus() {
	// TODO Auto-generated method stub
	return null;
}
}
