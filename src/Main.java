import model.Task;
import service.Scheduler;

import java.time.LocalDate;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Map<String, Task> tasks = new HashMap<>();

        tasks.put("Task Planning", new Task("Task Planning : ", 5, List.of()));
        tasks.put("Task Development", new Task("Task Development : ", 3, List.of("Task Planning")));
        tasks.put("Task Testing", new Task("Task Testing : ", 2, List.of("Task Development")));
        tasks.put("Task Deployment", new Task("Task Deployment : ", 4, List.of("Task Development", "Task Testing")));
        tasks.put("Task End Project", new Task("Task End Project : ", 2, List.of("Task Deployment")));

        Scheduler scheduler = new Scheduler();

        scheduler.schedule(tasks, LocalDate.of(2026, 1, 1));

        tasks.values().stream()
                .sorted(Comparator.comparing(Task::getStartDate))
                .forEach(t ->
                        System.out.printf(
                                "%s  Start: %s  End: %s%n",
                                t.getId(),
                                t.getStartDate(),
                                t.getEndDate()));
    }
}