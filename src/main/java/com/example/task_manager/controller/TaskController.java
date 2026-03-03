package com.example.task_manager.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.task_manager.model.Task;
import com.example.task_manager.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
	private final TaskRepository repository;

	@PostMapping
	public Task createTask(@RequestBody Task task) {
		return repository.save(task);
	}
}