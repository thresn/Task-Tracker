package com.springboot1.domain.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.springboot1.domain.entities.TaskPriority;
import com.springboot1.domain.entities.TaskStatus;

public record TaskDto(
UUID id,
String title,
String description,
LocalDateTime dueDate,
TaskPriority priority,
TaskStatus status

) {

}
