package com.springboot1.domain.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot1.domain.dto.TaskDto;
import com.springboot1.domain.entities.Task;
import com.springboot1.domain.mappers.TaskMapper;
import com.springboot1.domain.services.TaskService;

@RestController
@RequestMapping("/api/task-lists/{task_list_id}/tasks")
public class TaskController {

    private final TaskMapper taskMapper;
    private final TaskService taskService;
    
    public TaskController(TaskMapper taskMapper, TaskService taskService) {
        this.taskMapper = taskMapper;
        this.taskService = taskService;
    }

    @GetMapping
    public List<TaskDto> listTasksController(@PathVariable("task_list_id") UUID id){
        return taskService.listTasks(id).stream().map(taskMapper::toDto).toList();
    }

    @PostMapping
    public TaskDto createTaskController(
            @PathVariable("task_list_id") UUID id,
            @RequestBody TaskDto taskDto) {

        Task fromDtoTask = taskMapper.fromDto(taskDto);
        Task createdTask = taskService.createTask(id, fromDtoTask);

        return taskMapper.toDto(createdTask);
    }

    @GetMapping(path="/{task_id}")
    public Optional<TaskDto> getTaskController(
        @PathVariable("task_list_id") UUID taskListId,
        @PathVariable("task_id") UUID taskId)
        
        {    
            return taskService.getTask(taskListId, taskId).map(taskMapper::toDto);
        }
    
    
    @PutMapping(path="/{task_id}")
    public TaskDto updateTaskController(
        @PathVariable("task_list_id") UUID taskListId,
        @PathVariable("task_id") UUID taskId,
        @RequestBody TaskDto taskDto
    ){
        Task updatedTask = taskService.updateTask(
            taskListId, taskId, taskMapper.fromDto(taskDto)
            );

            return taskMapper.toDto(updatedTask);
    }

    @DeleteMapping(path="/{task_id}")
    public void deleteTaskController(
        @PathVariable("task_list_id") UUID taskListId,
        @PathVariable("task_id") UUID taskId
    ){
        taskService.deleteTask(taskListId, taskId);
    }
}
