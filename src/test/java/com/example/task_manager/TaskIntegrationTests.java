package com.example.task_manager;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.task_manager.model.Task;

// webEnvironment starts the server on a random available port
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TaskIntegrationTests {

	@Autowired
	private TestRestTemplate restTemplate;

	@Test
	void shouldCreateANewTask() {
		Task request = new Task();
		request.setTitle("Finish Integration Blog");

		ResponseEntity<Task> response = restTemplate.postForEntity("/api/tasks", request, Task.class);

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
		assertThat(response.getBody().getId()).isNotNull();
		assertThat(response.getBody().getTitle()).isEqualTo("Finish Integration Blog");
	}
}