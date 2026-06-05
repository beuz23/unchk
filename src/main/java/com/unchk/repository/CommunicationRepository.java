package com.unchk.repository;

import com.unchk.models.Communication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommunicationRepository
        extends JpaRepository<Communication, Long> {
}