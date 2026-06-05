package com.unchk.controller;

import com.unchk.models.Meeting;
import com.unchk.service.MeetingService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meetings")
@CrossOrigin("*")
public class MeetingController {

    private final MeetingService
            meetingService;

    public MeetingController(
            MeetingService meetingService
    ) {

        this.meetingService =
                meetingService;

    }

    @GetMapping
    public List<Meeting> getAll() {

        return meetingService
                .getAll();

    }

    @PostMapping
    public Meeting create(

            @RequestBody
            Meeting meeting

    ) {

        return meetingService
                .create(meeting);

    }

    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable
            Long id

    ) {

        meetingService
                .delete(id);

    }

}
