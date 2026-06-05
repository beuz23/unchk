package com.unchk.service;

import com.unchk.models.Communication;
import com.unchk.repository.CommunicationRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommunicationService {

    private final CommunicationRepository repository;

    public CommunicationService(
            CommunicationRepository repository
    ) {

        this.repository =
                repository;

    }

    public List<Communication> getAll() {

        return repository.findAll();

    }

    public Communication create(
            Communication communication
    ) {

        return repository.save(
                communication
        );

    }

    public Communication update(

            Long id,

            Communication communication

    ) {

        Communication existing =
                repository
                        .findById(id)
                        .orElseThrow();

        existing.setTitle(
                communication.getTitle()
        );

        existing.setType(
                communication.getType()
        );

        existing.setDateEvent(
                communication.getDateEvent()
        );

        existing.setDescription(
                communication.getDescription()
        );

        existing.setAuthor(
                communication.getAuthor()
        );

        existing.setRoleAccess(
                communication.getRoleAccess()
        );

        existing.setDocumentPath(
                communication.getDocumentPath()
        );

        return repository.save(
                existing
        );

    }

    public void delete(
            Long id
    ) {

        repository.deleteById(
                id
        );

    }

}