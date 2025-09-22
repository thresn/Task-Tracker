package com.springboot1.domain.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.springboot1.domain.entities.Task;
import com.springboot1.domain.entities.TaskList;
import com.springboot1.domain.entities.TaskPriority;
import com.springboot1.domain.entities.TaskStatus;
import com.springboot1.domain.repository.TaskListRepository;
import com.springboot1.domain.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    public TaskServiceImpl(TaskRepository taskRepository,TaskListRepository taskListRepository) {
        this.taskRepository = taskRepository;
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<Task> listTasks(UUID taskListId) {
        return taskRepository.findByTaskListId(taskListId);
    }

    @Override
    public Task createTask(UUID taskListId, Task task) {
        
        if(task.getId()!=null){
            throw new IllegalArgumentException("Task'ın id'si yokk");
        }

        if(task.getTitle()==null || task.getTitle().isBlank()){
            throw new IllegalArgumentException("Task title yok");

        }

        TaskPriority taskPriority=Optional.ofNullable(task.getTask_pirority()).orElse(TaskPriority.MEDUIM);

        TaskStatus taskStatus= TaskStatus.OPEN;

        TaskList taskList=taskListRepository.findById(taskListId)
            .orElseThrow(()-> new IllegalArgumentException("Invalid task list id"));

        LocalDateTime now=LocalDateTime.now();
        Task taskToSave= new Task(
            null,
            task.getTitle(),
            task.getDescription(),
            taskList,
            task.getDue_date(),
            taskStatus,
            taskPriority,
            now,
            now
        );

        return taskRepository.save(taskToSave);
    }

    @Override
    public Optional<Task> getTask(UUID taskListId, UUID taskId) {
        return taskRepository.findByTaskListIdAndId(taskListId, taskId);
    }

    @Transactional
    @Override
    public Task updateTask(UUID taskListId, UUID taskId, Task task) {

        if(task.getId()==null){
            throw new IllegalArgumentException("no id");
        }

        if(!Objects.equals(taskId, task.getId())){
            throw new IllegalArgumentException("no id matches");
        }

        if(task.getTask_pirority()==null){
            throw new IllegalArgumentException("no pirority");

        }
        
        if(task.getTask_status()==null){
            throw new IllegalArgumentException("no status");

        }

       Task existTask= taskRepository.findByTaskListIdAndId(taskListId, taskId)
        .orElseThrow(()-> new IllegalArgumentException("task not found"));

        existTask.setTitle(task.getTitle());
        existTask.setDescription(task.getDescription());
        existTask.setDue_date(task.getDue_date());
        existTask.setTask_pirority(task.getTask_pirority());
        existTask.setTask_status(task.getTask_status());
        existTask.setUpdated(LocalDateTime.now());

        return taskRepository.save(existTask);
       
    }
    @Transactional
    @Override
    public void deleteTask(UUID taskListId, UUID taskId) {
        
        taskRepository.deleteByTaskListIdAndId(taskListId, taskId);
    }

  
}
