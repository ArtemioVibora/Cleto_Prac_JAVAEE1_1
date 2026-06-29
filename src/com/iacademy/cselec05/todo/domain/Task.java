package com.iacademy.cselec05.todo.domain;

import java.util.UUID;

public class Task {

    private String task;
    private String id;

    public Task() {
        this.id = UUID.randomUUID().toString();
    }

    public void setTask(String task) {
        this.task = task;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTask() {
        return task;
    }

    public String getId() {
        return id;
    }
}
