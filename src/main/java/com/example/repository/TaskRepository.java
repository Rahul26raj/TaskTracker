package com.example.repository;

import java.util.Collection;

import com.example.model.Task;

public interface TaskRepository {

	Collection<Task> findAll();

}
