package com.gustavo.todo.service;

import com.gustavo.todo.model.Task;
import com.gustavo.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task createTask(Task task) {

        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Título da tarefa não pode ser vazio");
        }

        List<Task> tasks = repository.findAll();
        long nextId = 1;

        for (Task t : tasks) {
            if (t.getId() >= nextId) {
                nextId = t.getId() + 1;
            }
        }

        task.setId(nextId);
        task.setCompleted(false);

        tasks.add(task);
        repository.saveAll(tasks);

        return task;
    }

    public void toggleCompleted(Long id) {
        List<Task> tasks = repository.findAll();

        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                task.setCompleted(!task.isCompleted());
                break;
            }
        }

        repository.saveAll(tasks);
    }

    public void deleteTask(Long id) {
        List<Task> tasks = repository.findAll();

        Task taskToRemove = null;

        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                taskToRemove = task;
                break;
            }
        }

        if (taskToRemove != null) {
            tasks.remove(taskToRemove);
            repository.saveAll(tasks);
        }
    }
}
