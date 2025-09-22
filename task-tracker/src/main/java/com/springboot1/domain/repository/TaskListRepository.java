package com.springboot1.domain.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot1.domain.entities.TaskList;

@Repository
public interface TaskListRepository extends JpaRepository<TaskList,UUID> {

}
