package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.model.Task;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final ConcurrentHashMap<Long, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public TaskService() {
        create(new TaskRequest("Learn Spring Boot", "Build your first REST API", false));
        create(new TaskRequest("Deploy application", "Deploy the API using Render", false));
    }

    public Task create(TaskRequest request) {
        long id = idGenerator.incrementAndGet();
        Task task = new Task(id, request.title(), request.description(), request.completed());
        tasks.put(id, task);
        return task;
    }

    public List<Task> findAll() {
        return tasks.values().stream()
                .sorted(Comparator.comparing(Task::id))
                .toList();
    }

    public Task findById(Long id) {
        Task task = tasks.get(id);
        if (task == null) {
            throw new TaskNotFoundException(id);
        }
        return task;
    }

    public Task update(Long id, TaskRequest request) {
        if (!tasks.containsKey(id)) {
            throw new TaskNotFoundException(id);
        }
        Task updated = new Task(id, request.title(), request.description(), request.completed());
        tasks.put(id, updated);
        return updated;
    }

    public void delete(Long id) {
        if (tasks.remove(id) == null) {
            throw new TaskNotFoundException(id);
        }
    }
}
