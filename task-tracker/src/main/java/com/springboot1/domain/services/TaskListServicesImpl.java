package com.springboot1.domain.services;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.springboot1.domain.entities.Task;
import com.springboot1.domain.entities.TaskList;
import com.springboot1.domain.repository.TaskListRepository;

@Service
public class TaskListServicesImpl implements TaskListService {

    private final TaskListRepository taskListRepository;
    

    public TaskListServicesImpl(TaskListRepository taskListRepository) {
        this.taskListRepository = taskListRepository;
    }


    @Override
    public List<TaskList> listTaskLists() {
       
        return taskListRepository.findAll();
    }


    @Override
    public TaskList createTaskList(TaskList taskList) {
        if(taskList.getId()!=null){
            throw new IllegalArgumentException("Task listin zaten id'si var");
        }

        if(taskList.getTitle()==null||taskList.getTitle().isBlank()){
            throw new IllegalArgumentException("Task listin titleı yok");

        }
        LocalDateTime now=LocalDateTime.now();
        return taskListRepository.save(new TaskList(
            null,
            taskList.getTitle(),
            taskList.getDescription(),
            null,
            now,
            now
        )

        );
    }


    @Override
    public Optional<TaskList> getTaskList(UUID id) {
        return taskListRepository.findById(id);
    }

    @Transaction
    @Override
    public TaskList updateTaskList(UUID id, TaskList taskList) {
       if(taskList.getId()==null){
        throw new IllegalArgumentException("Task List must have an ID");
       }


       TaskList existingTaskList= taskListRepository.findById(id).orElseThrow(
        ()-> new IllegalArgumentException("Task List not found"));

       existingTaskList.setTitle(taskList.getTitle());
       existingTaskList.setDescription(taskList.getDescription());
       existingTaskList.setUpdated(LocalDateTime.now());

       return taskListRepository.save(existingTaskList);

    }

    @Transaction
    @Override
    public void deleteTaskList(UUID id) {
         taskListRepository.deleteById(id);
    }

}
