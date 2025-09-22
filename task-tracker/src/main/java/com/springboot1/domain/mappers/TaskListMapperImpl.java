package com.springboot1.domain.mappers;

import java.util.List;
import java.util.Optional;

import javax.print.attribute.standard.MediaSize.Other;

import org.hibernate.engine.jdbc.Size;
import org.springframework.stereotype.Component;

import com.springboot1.domain.dto.TaskListDto;
import com.springboot1.domain.entities.Task;
import com.springboot1.domain.entities.TaskList;
import com.springboot1.domain.entities.TaskStatus;

@Component
public class TaskListMapperImpl implements TaskListMapper {

    private final TaskMapper taskMapper;

    public TaskListMapperImpl(TaskMapper taskMapper){
        this.taskMapper = taskMapper;
    }
    

    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        return new TaskList(
            taskListDto.id(),
            taskListDto.title(),
            taskListDto.description(),
            Optional.ofNullable(taskListDto.tasksDto())
                .map(tasksDto -> tasksDto.stream()
                .map(taskMapper::fromDto)
                .toList()
                ).orElse(null),
                null,
                null
            
        );
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        return new TaskListDto(
            taskList.getId(),
            taskList.getTitle(),
            taskList.getDescription(),
            Optional.ofNullable(taskList.getTasks())
                .map(List::size).orElse(null),
                
            Optional.ofNullable(taskList.getTasks())
                .map(tasks -> 
                        tasks.stream().map(taskMapper::toDto).toList()
                    ).orElse(null),

            calculateTaskListStatus(taskList.getTasks())
        );

    }

    private Double calculateTaskListStatus(List<Task> tasks){

            if(tasks==null){
                return null;
            }

            long closedTasks=tasks.stream().filter(task -> TaskStatus.CLOSED==task.getTask_status()).count();

            return (double) closedTasks/tasks.size();
    } 

   
    
}
