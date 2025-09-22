package com.springboot1.domain.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.springboot1.domain.dto.TaskDto;
import com.springboot1.domain.entities.Task;

public interface TaskService {
    List<Task> listTasks(UUID taskListId);
    Task createTask(UUID taskListId ,Task task);
    Optional<Task> getTask(UUID taskListId, UUID taskId);
    Task updateTask(UUID taskListId,UUID taskId, Task taskDto);
    void deleteTask(UUID taskListId, UUID taskId);


}
