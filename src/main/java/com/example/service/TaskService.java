package com.example.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Task;
import com.example.repository.TaskRepository;

@Service
public class TaskService {
@Autowired
private TaskRepository repo;

	public List<Task> getPendingTasks() {
		
		return repo.findAll().stream().filter(t->"PENDING".equals(t.getStatus()))
				.collect(Collectors.toList());
	}

}
