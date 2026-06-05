package com.unchk.dto;

public class DashboardStats {

    private Long students;

    private Long formations;

    private Long teachers;

    private Long schedules;

    private Long communications;

    public DashboardStats() {
    }

    public Long getStudents() {
        return students;
    }

    public void setStudents(Long students) {
        this.students = students;
    }

    public Long getFormations() {
        return formations;
    }

    public void setFormations(Long formations) {
        this.formations = formations;
    }

    public Long getTeachers() {
        return teachers;
    }

    public void setTeachers(Long teachers) {
        this.teachers = teachers;
    }

    public Long getSchedules() {
        return schedules;
    }

    public void setSchedules(Long schedules) {
        this.schedules = schedules;
    }

    public Long getCommunications() {
        return communications;
    }

    public void setCommunications(Long communications) {
        this.communications = communications;
    }
}