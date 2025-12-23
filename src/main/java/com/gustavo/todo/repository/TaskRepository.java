package com.gustavo.todo.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gustavo.todo.model.Task;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final File file = new File("src/main/resources/tasks.json");

    public List<Task> findAll() {
        try {
            if (!file.exists()) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(file, new TypeReference<List<Task>>() {});
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler tasks.json", e);
        }
    }

    public void saveAll(List<Task> tasks) {
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, tasks);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar tasks.json", e);
        }
    }
}
