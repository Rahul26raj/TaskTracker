package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Task;
import com.example.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class TaskController {
@Autowired
private TaskService service;

@GetMapping
public List<Task> getAll(){
	return service.getPendingTasks();
}
}
