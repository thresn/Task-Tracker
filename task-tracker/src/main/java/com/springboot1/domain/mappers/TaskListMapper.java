package com.springboot1.domain.mappers;

import com.springboot1.domain.dto.TaskListDto;
import com.springboot1.domain.entities.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);
    TaskListDto toDto(TaskList taskList);
    

}
