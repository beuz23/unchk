package com.unchk.repository;

import com.unchk.models.Schedule;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleRepository
        extends JpaRepository<Schedule, Long> {
}
