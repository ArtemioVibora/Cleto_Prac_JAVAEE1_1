<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<body>
    <h1>Tasks</h1>
    <ul>
        <c:forEach var="task" items="${tasks}" >
            <li id="task-${task.id}">
                <span><c:out value="${task.task}"/></span>
                <button onclick="deleteTask('${task.id}')" style="color: red; cursor: pointer;">Delete</button>

            </li>
        </c:forEach>
    </ul>
    <h4>Add New Task</h4>
    <form action="/to-do/tasks" method="post">
        <input type="text" name="taskName" />
        <button type="submit">Add Task</button>
    </form>
    <script>
    function deleteTask(id) {
        if (confirm("Are you sure you want to delete this task?")) {
            // Send a native HTTP DELETE request directly to your servlet
            fetch('/to-do/tasks?taskId=' + id, {
                method: 'DELETE'
            })
            .then(response => {
                if (response.ok) {
                    // Instantly remove the element from the webpage UI without reloading!
                    document.getElementById('task-' + id).remove();
                } else {
                    alert('Failed to delete task.');
                }
            })
            .catch(error => console.error('Error:', error));
        }
    }
    </script>
</body>