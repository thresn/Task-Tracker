package com.springboot1.domain.dto;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public record TaskListDto(
UUID id,
String title,
String description,
Integer count,
List<TaskDto> tasksDto,
Double progress

) {

}
