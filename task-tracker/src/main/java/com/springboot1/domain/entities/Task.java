package com.springboot1.domain.entities;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tasks")

public class Task {

        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        @Column(name="id",updatable = false,nullable = false)
        private UUID id;


        @Column(name="title",nullable = false)
        private String title;

        @Column(name="description")
        private String description;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name="task_list_id")
        private TaskList taskList;

        @Column(name="due_date")
        private LocalDateTime due_date;

        @Column(name="task_status", nullable=false)
        private TaskStatus task_status;

        @Column(name="task_pirority", nullable=false)
        private TaskPriority task_pirority;

        @Column(name="created", nullable=false)
        private LocalDateTime created;

        @Column(name="updated", nullable=false)
        private LocalDateTime updated;

        public Task() {

        }

        public Task(UUID id, String title, String description, TaskList taskList, LocalDateTime due_date,
                TaskStatus task_status, TaskPriority task_pirority, LocalDateTime created, LocalDateTime updated) {
            this.id = id;
            this.title = title;
            this.description = description;
            this.taskList = taskList;
            this.due_date = due_date;
            this.task_status = task_status;
            this.task_pirority = task_pirority;
            this.created = created;
            this.updated = updated;
        }

        public UUID getId() {
            return id;
        }

        public void setId(UUID id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public TaskList getTaskList() {
            return taskList;
        }

        public void setTaskList(TaskList taskList) {
            this.taskList = taskList;
        }

        public LocalDateTime getDue_date() {
            return due_date;
        }

        public void setDue_date(LocalDateTime due_date) {
            this.due_date = due_date;
        }

        public TaskStatus getTask_status() {
            return task_status;
        }

        public void setTask_status(TaskStatus task_status) {
            this.task_status = task_status;
        }

        public TaskPriority getTask_pirority() {
            return task_pirority;
        }

        public void setTask_pirority(TaskPriority task_pirority) {
            this.task_pirority = task_pirority;
        }

        public LocalDateTime getCreated() {
            return created;
        }

        public void setCreated(LocalDateTime created) {
            this.created = created;
        }

        public LocalDateTime getUpdated() {
            return updated;
        }

        public void setUpdated(LocalDateTime updated) {
            this.updated = updated;
        }

        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + ((id == null) ? 0 : id.hashCode());
            result = prime * result + ((title == null) ? 0 : title.hashCode());
            result = prime * result + ((description == null) ? 0 : description.hashCode());
            result = prime * result + ((taskList == null) ? 0 : taskList.hashCode());
            result = prime * result + ((due_date == null) ? 0 : due_date.hashCode());
            result = prime * result + ((task_status == null) ? 0 : task_status.hashCode());
            result = prime * result + ((task_pirority == null) ? 0 : task_pirority.hashCode());
            result = prime * result + ((created == null) ? 0 : created.hashCode());
            result = prime * result + ((updated == null) ? 0 : updated.hashCode());
            return result;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj)
                return true;
            if (obj == null)
                return false;
            if (getClass() != obj.getClass())
                return false;
            Task other = (Task) obj;
            if (id == null) {
                if (other.id != null)
                    return false;
            } else if (!id.equals(other.id))
                return false;
            if (title == null) {
                if (other.title != null)
                    return false;
            } else if (!title.equals(other.title))
                return false;
            if (description == null) {
                if (other.description != null)
                    return false;
            } else if (!description.equals(other.description))
                return false;
            if (taskList == null) {
                if (other.taskList != null)
                    return false;
            } else if (!taskList.equals(other.taskList))
                return false;
            if (due_date == null) {
                if (other.due_date != null)
                    return false;
            } else if (!due_date.equals(other.due_date))
                return false;
            if (task_status != other.task_status)
                return false;
            if (task_pirority != other.task_pirority)
                return false;
            if (created == null) {
                if (other.created != null)
                    return false;
            } else if (!created.equals(other.created))
                return false;
            if (updated == null) {
                if (other.updated != null)
                    return false;
            } else if (!updated.equals(other.updated))
                return false;
            return true;
        }

        @Override
        public String toString() {
            return "Task [id=" + id + ", title=" + title + ", description=" + description + ", taskList=" + taskList
                    + ", due_date=" + due_date + ", task_status=" + task_status + ", task_pirority=" + task_pirority
                    + ", created=" + created + ", updated=" + updated + "]";
        }

       
        

}
