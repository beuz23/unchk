package com.unchk.repository;

import com.unchk.models.Meeting;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MeetingRepository
extends JpaRepository<
        Meeting,
        Long
        > {
}