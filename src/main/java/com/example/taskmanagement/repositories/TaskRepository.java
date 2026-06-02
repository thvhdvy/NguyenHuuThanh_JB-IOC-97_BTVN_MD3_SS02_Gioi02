package com.example.taskmanagement.repositories;

import com.example.taskmanagement.models.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class TaskRepository {
    private final List<Task> tasks;
    public TaskRepository() {
        tasks = new ArrayList<>();

        tasks.add(new Task(1, "Learn Spring Boot", "Study REST API", "HIGH", 1));

        tasks.add(new Task(2, "Do Homework", "Complete Java exercises", "MEDIUM", 2));

        tasks.add(new Task(3, "Write Report", "Finish project report", "HIGH", 1));

        tasks.add(new Task(4, "Fix Bug", "Resolve login issue", "LOW", 3));

        tasks.add(new Task(5, "Database Design", "Create ERD and schema", "MEDIUM", 2));

        tasks.add(new Task(6, "Implement Authentication",
                "Add login and register features", "HIGH", 3));

        tasks.add(new Task(7, "Write Unit Tests",
                "Create test cases for services", "MEDIUM", 2));

        tasks.add(new Task(8, "Refactor Code",
                "Improve code readability and structure", "LOW", 1));

        tasks.add(new Task(9, "Deploy Application",
                "Deploy project to production server", "HIGH", 3));

        tasks.add(new Task(10, "Update Documentation",
                "Update API documentation", "MEDIUM", 3));
    }

    public List<Task> findAll() {
        return tasks;
    }

    public void save(Task task) {
        tasks.add(task);
    }
}
