package com.unchk.service;

import com.unchk.models.Schedule;
import com.unchk.repository.ScheduleRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public ScheduleService(
            ScheduleRepository scheduleRepository
    ) {
        this.scheduleRepository = scheduleRepository;
    }

    public List<Schedule> getAll() {

        return scheduleRepository.findAll();

    }

    public Schedule create(
            Schedule schedule
    ) {

        return scheduleRepository.save(
                schedule
        );

    }

    public void delete(
            Long id
    ) {

        scheduleRepository.deleteById(
                id
        );

    }

}