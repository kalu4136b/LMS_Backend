package com.lms.lms.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;


    @Data
    @Entity
    @Table(name = "tasks")
    public class Task {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;
        private int duration;     // in minutes or hours — clarify in UI
        private int priority;     // lower number = higher priority
        private LocalDateTime startTime;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getDuration() {
            return duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }

        public int getPriority() {
            return priority;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public LocalDateTime getStartTime() {
            return startTime;
        }

        public void setStartTime(LocalDateTime startTime) {
            this.startTime = startTime;
        }

        public List<Long> getDependencies() {
            return dependencies;
        }

        public void setDependencies(List<Long> dependencies) {
            this.dependencies = dependencies;
        }

        @ElementCollection
        @CollectionTable(
                name = "task_dependencies",
                joinColumns = @JoinColumn(name = "task_id")
        )
        @Column(name = "dependency_id")
        private List<Long>dependencies;
    }

