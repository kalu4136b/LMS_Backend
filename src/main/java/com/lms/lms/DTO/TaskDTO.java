package com.lms.lms.DTO;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskDTO {
    private Long id;
    private String name;
    private int duration;
    private LocalDateTime computedStart;
    private LocalDateTime computedEnd;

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

    public LocalDateTime getComputedStart() {
        return computedStart;
    }

    public void setComputedStart(LocalDateTime computedStart) {
        this.computedStart = computedStart;
    }

    public LocalDateTime getComputedEnd() {
        return computedEnd;
    }

    public void setComputedEnd(LocalDateTime computedEnd) {
        this.computedEnd = computedEnd;
    }
}
