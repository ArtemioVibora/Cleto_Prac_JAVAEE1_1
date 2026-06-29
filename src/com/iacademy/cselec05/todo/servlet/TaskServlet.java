package com.iacademy.cselec05.todo.servlet;

import com.iacademy.cselec05.todo.domain.Task;
import com.iacademy.cselec05.todo.factory.ObjectFactory;
import com.iacademy.cselec05.todo.repo.TaskRepository;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class TaskServlet extends HttpServlet {

    public static ObjectFactory objectFactory = new ObjectFactory();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        TaskRepository taskRepository = objectFactory.getTaskRepository();
        List<Task> taskList = taskRepository.getTaskList();

        req.setAttribute("tasks", taskList);

        req.getRequestDispatcher("/WEB-INF/views/task-list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String taskName = req.getParameter("taskName");

        Task task = new Task();
        task.setTask(taskName);

        TaskRepository taskRepository = objectFactory.getTaskRepository();
        taskRepository.save(task);

        List<Task> taskList = taskRepository.getTaskList();
        req.setAttribute("tasks", taskList);

        req.getRequestDispatcher("/WEB-INF/views/task-list.jsp").forward(req, resp);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        TaskRepository taskRepository = objectFactory.getTaskRepository();

        String taskId = req.getParameter("taskId");


        taskRepository.delete(taskId);

    }
}
