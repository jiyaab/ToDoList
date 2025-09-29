package com.ty.todolist.Service; // <-- CORRECTED PACKAGE

import com.ty.todolist.Entity.Task; // <-- CORRECTED IMPORT
import com.ty.todolist.Repository.TaskRepository; // <-- CORRECTED IMPORT
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task saveTask(Task task) { return taskRepository.save(task); }
    public List<Task> getAllTasks() { return taskRepository.findAll(); }
    public Optional<Task> getTaskById(Long id) { return taskRepository.findById(id); }
    public void deleteTask(Long id) { taskRepository.deleteById(id); }
    
    public Optional<Task> toggleTaskCompletion(Long id) {
        return taskRepository.findById(id)
            .map(task -> {
                task.setCompleted(!task.isCompleted());
                return taskRepository.save(task);
            });
    }
}