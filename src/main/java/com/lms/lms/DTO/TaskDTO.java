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
}
