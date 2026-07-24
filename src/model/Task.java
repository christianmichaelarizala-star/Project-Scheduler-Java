package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Task {

    private String id;
    private int duration;
    private List<String> dependencies = new ArrayList<>();

    private LocalDate startDate;
    private LocalDate endDate;

    public Task(String id, int duration, List<String> dependencies) {
        this.id = id;
        this.duration = duration;
        this.dependencies = dependencies;
    }

    public String getId() {
        return id;
    }

    public int getDuration() {
        return duration;
    }

    public List<String> getDependencies() {
        return dependencies;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
