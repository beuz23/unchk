package com.unchk.service;

import com.unchk.models.Meeting;
import com.unchk.repository.MeetingRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MeetingService {

    private final MeetingRepository
            meetingRepository;

    public MeetingService(
            MeetingRepository meetingRepository
    ) {

        this.meetingRepository =
                meetingRepository;

    }

    public List<Meeting> getAll() {

        return meetingRepository
                .findAll();

    }

    public Meeting create(
            Meeting meeting
    ) {

        return meetingRepository
                .save(meeting);

    }

    public void delete(
            Long id
    ) {

        meetingRepository
                .deleteById(id);

    }

}
