package service;

import model.Task;

import java.time.LocalDate;
import java.util.*;

public class Scheduler {

    public void schedule(Map<String, Task> tasks, LocalDate projectStart) {

        List<Task> ordered = topologicalSort(tasks);

        for (Task task : ordered) {

            LocalDate start = projectStart;

            for (String depId : task.getDependencies()) {

                Task dep = tasks.get(depId);

                if (dep.getEndDate().plusDays(1).isAfter(start)) {
                    start = dep.getEndDate().plusDays(1);
                }
            }

            task.setStartDate(start);
            task.setEndDate(start.plusDays(task.getDuration() - 1));
        }
    }

    private List<Task> topologicalSort(Map<String, Task> tasks) {

        List<Task> result = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Set<String> visiting = new HashSet<>();

        for (Task task : tasks.values()) {
            dfs(task, tasks, visited, visiting, result);
        }

        return result;
    }

    private void dfs(Task task,
                     Map<String, Task> tasks,
                     Set<String> visited,
                     Set<String> visiting,
                     List<Task> result) {

        if (visited.contains(task.getId()))
            return;

        if (visiting.contains(task.getId()))
            throw new RuntimeException("Circular dependency detected");

        visiting.add(task.getId());

        for (String dep : task.getDependencies()) {
            dfs(tasks.get(dep), tasks, visited, visiting, result);
        }

        visiting.remove(task.getId());
        visited.add(task.getId());

        result.add(task);
    }
}
