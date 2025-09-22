package com.springboot1.domain.mappers;

import org.springframework.stereotype.Component;

import com.springboot1.domain.dto.TaskDto;
import com.springboot1.domain.entities.Task;


@Component
public class TaskMapperImpl implements TaskMapper{


    @Override
    public Task fromDto(TaskDto taskDto) {
        return new Task(
            taskDto.id(),
            taskDto.title(),
            taskDto.description(),
            null,
            taskDto.dueDate(),
            taskDto.status(),
            taskDto.priority(),
            null,
            null
        
        );
    }

    @Override
    public TaskDto toDto(Task task) {
        return new TaskDto(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getDue_date(),
            task.getTask_pirority(),
            task.getTask_status()
        );
    }

}
