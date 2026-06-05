package com.unchk.controller;

import com.unchk.models.Schedule;
import com.unchk.service.ScheduleService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")
@CrossOrigin("*")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(
            ScheduleService scheduleService
    ) {
        this.scheduleService = scheduleService;
    }

    @GetMapping
    public List<Schedule> getAll() {

        return scheduleService.getAll();

    }

    @PostMapping
    public Schedule create(
            @RequestBody Schedule schedule
    ) {

        return scheduleService.create(
                schedule
        );

    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ) {

        scheduleService.delete(id);

    }

}