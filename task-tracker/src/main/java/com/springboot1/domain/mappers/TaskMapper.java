package com.springboot1.domain.mappers;

import com.springboot1.domain.dto.TaskDto;
import com.springboot1.domain.entities.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);
    TaskDto toDto(Task task);
    

}
