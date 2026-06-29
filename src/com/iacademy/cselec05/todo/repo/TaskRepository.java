package com.iacademy.cselec05.todo.repo;

import com.iacademy.cselec05.todo.domain.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    private List<Task> taskList = new ArrayList<>();

    public List<Task> getTaskList() {
        return this.taskList;
    }

    public void save(Task task)
    {
        this.taskList.add(task);
    }

    public void delete(String id)
    {
        this.taskList.removeIf(task -> task.getId().equals(id));
    }
}
