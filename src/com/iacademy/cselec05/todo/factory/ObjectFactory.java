package com.iacademy.cselec05.todo.factory;

import com.iacademy.cselec05.todo.domain.Task;
import com.iacademy.cselec05.todo.repo.TaskRepository;

public class ObjectFactory {

    private final TaskRepository taskRepository = new TaskRepository();

    public TaskRepository getTaskRepository() {
        return taskRepository;
    }
}
