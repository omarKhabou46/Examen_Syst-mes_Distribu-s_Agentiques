package com.enset.beneficiereservice.query.eventHandler;

import com.enset.beneficiereservice.events.CreateBeneficiereEvent;
import com.enset.beneficiereservice.query.dao.BeneficiereRepo;
import com.enset.beneficiereservice.query.entity.Beneficiere;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BeneficiereEventHandler {

    private final BeneficiereRepo beneficiereRepo;

    @EventHandler
    public void handleCreateBeneficiereEvent(CreateBeneficiereEvent createBeneficiereEvent) {
        Beneficiere beneficiere = Beneficiere.builder()
                .id(createBeneficiereEvent.id())
                .nom(createBeneficiereEvent.nom())
                .prenom(createBeneficiereEvent.prenom())
                .rib(createBeneficiereEvent.rib())
                .type(createBeneficiereEvent.type())
                .solde(createBeneficiereEvent.solde())
                .build();
        beneficiereRepo.save(beneficiere);
    }



}
