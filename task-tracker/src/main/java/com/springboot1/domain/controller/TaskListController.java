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

import com.springboot1.domain.dto.TaskListDto;
import com.springboot1.domain.entities.TaskList;
import com.springboot1.domain.mappers.TaskListMapper;
import com.springboot1.domain.services.TaskListService;

@RestController
@RequestMapping(path="/api/task-lists")
public class TaskListController {

    private TaskListService taskListService;
    private TaskListMapper taskListMapper;

    public TaskListController(TaskListService taskListService, TaskListMapper taskListMapper) {
        this.taskListService = taskListService;
        this.taskListMapper = taskListMapper;
    }

    @GetMapping
    public List<TaskListDto> listTaskLists(){
        return taskListService.listTaskLists()
            .stream()
            .map(taskListMapper::toDto)
            .toList();
    }

    @PostMapping
    public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto) {
        TaskList entity = taskListMapper.fromDto(taskListDto);
        TaskList createdTaskList = taskListService.createTaskList(entity);
        return taskListMapper.toDto(createdTaskList);
    }


    @GetMapping(path="/{task_list_id}")
    public Optional<TaskListDto> getTaskList(@PathVariable("task_list_id") UUID taskListId){
        return taskListService.getTaskList(taskListId).map(taskListMapper::toDto);
    }


    @PutMapping(path="/{task_list_id}")
    public TaskListDto updateTaskList(
        @PathVariable("task_list_id") UUID taskListId,
        @RequestBody TaskListDto taskListDto)
        {//önce dto dan entitiye çevir. db güncelle. sonra entitiy den dto ya çevirerek return et
            TaskList updatedTaskList=taskListService.updateTaskList(taskListId, taskListMapper.fromDto(taskListDto));

            return taskListMapper.toDto(updatedTaskList);
        }


    @DeleteMapping(path="/{task_list_id}")
    public void deleteTaskList(@PathVariable("task_list_id") UUID taskListId){
        taskListService.deleteTaskList(taskListId);
    }

}
