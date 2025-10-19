package com.lms.lms.Service;

import com.lms.lms.DTO.TaskDTO;
import com.lms.lms.Model.Task;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TaskService {

    // Computes the full schedule with dependency-aware start and end times
    public List<TaskDTO> computeSchedule(List<Task> tasks) {
        Map<Long, Task> taskMap = tasks.stream()
                .collect(Collectors.toMap(Task::getId, t -> t));

        Map<Long, LocalDateTime> startTimes = new HashMap<>();
        for (Task task : tasks) {
            startTimes.put(task.getId(), LocalDateTime.MAX);
        }

        for (Task task : tasks) {
            if (task.getDependencies() == null || task.getDependencies().isEmpty()) {
                startTimes.put(task.getId(), task.getStartTime());
            }
        }

        Set<Long> visited = new HashSet<>();
        for (Task task : tasks) {
            visit(task.getId(), taskMap, startTimes, visited);
        }

        List<TaskDTO> result = new ArrayList<>();
        for (Task task : tasks) {
            LocalDateTime start = startTimes.get(task.getId());
            TaskDTO dto = new TaskDTO();
            dto.setId(task.getId());
            dto.setName(task.getName());
            dto.setDuration(task.getDuration());
            dto.setComputedStart(start);
            dto.setComputedEnd(start.plusHours(task.getDuration()));
            result.add(dto);
        }

        return result;
    }

    // Recursive DFS to compute start time based on dependencies
    private LocalDateTime visit(Long id, Map<Long, Task> taskMap,
                                Map<Long, LocalDateTime> startTimes, Set<Long> visited) {
        if (visited.contains(id)) return startTimes.get(id);
        visited.add(id);

        Task task = taskMap.get(id);
        LocalDateTime maxEnd = task.getStartTime() != null ? task.getStartTime() : LocalDateTime.MIN;

        for (Long depId : task.getDependencies()) {
            LocalDateTime depEnd = visit(depId, taskMap, startTimes, visited)
                    .plusHours(taskMap.get(depId).getDuration());
            if (depEnd.isAfter(maxEnd)) {
                maxEnd = depEnd;
            }
        }

        startTimes.put(id, maxEnd);
        return maxEnd;
    }

    // Computes the correct start time for a task based on its dependencies
    public LocalDateTime computeStartTimeFromDependencies(Task task, List<Task> allTasks) {
        if (task.getDependencies() == null || task.getDependencies().isEmpty()) {
            return task.getStartTime(); // No dependencies, use provided start time
        }

        Map<Long,Task> taskMap = allTasks.stream()
                .collect(Collectors.toMap(Task::getId, t -> t));

        LocalDateTime latestEnd = LocalDateTime.MIN;

        for (Long depId : task.getDependencies()) {
            Task dep = taskMap.get(depId);
            if (dep != null && dep.getStartTime() != null) {
                LocalDateTime depEnd = dep.getStartTime().plusHours(dep.getDuration());
                if (depEnd.isAfter(latestEnd)) {
                    latestEnd = depEnd;
                }
            }
        }

        return latestEnd;
    }
}