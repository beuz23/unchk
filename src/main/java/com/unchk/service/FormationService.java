package com.unchk.service;

import com.unchk.models.Formation;
import com.unchk.repository.FormationRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FormationService {

    private final FormationRepository
            formationRepository;

    public FormationService(
            FormationRepository formationRepository
    ) {

        this.formationRepository =
                formationRepository;

    }

    public List<Formation> getAll() {

        return formationRepository
                .findAll();

    }

    public Formation create(
            Formation formation
    ) {

        return formationRepository
                .save(
                        formation
                );

    }

    public Formation update(

            Long id,

            Formation formation

    ) {

        Formation existing =
                formationRepository
                        .findById(id)
                        .orElseThrow();

        existing.setNom(
                formation.getNom()
        );

        existing.setDescription(
                formation.getDescription()
        );

        existing.setDateDebut(
                formation.getDateDebut()
        );

        existing.setDateFin(
                formation.getDateFin()
        );

        existing.setTypeFormation(
                formation.getTypeFormation()
        );

        existing.setNiveau(
                formation.getNiveau()
        );

        existing.setMontantFinancement(
                formation.getMontantFinancement()
        );

        existing.setTypeFinancement(
                formation.getTypeFinancement()
        );

        existing.setNombreHommes(
                formation.getNombreHommes()
        );

        existing.setNombreFemmes(
                formation.getNombreFemmes()
        );

        return formationRepository
                .save(
                        existing
                );

    }

    public void delete(
            Long id
    ) {

        formationRepository
                .deleteById(id);

    }

}