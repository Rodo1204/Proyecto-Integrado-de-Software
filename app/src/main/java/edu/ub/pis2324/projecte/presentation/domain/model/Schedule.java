package edu.ub.pis2324.projecte.presentation.domain.model;

public class Schedule {
    private String day;
    private String time;

    public Schedule() {
        // Default constructor required for calls to DataSnapshot.getValue(Schedule.class)
    }

    public Schedule(String day, String time) {
        this.day = day;
        this.time = time;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}

