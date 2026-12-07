package com.enset.virementservice.query.eventHandler;

import com.enset.sharedEvents.CreateVirementEvent;
import com.enset.virementservice.query.dao.VirementRepo;
import com.enset.virementservice.query.entity.Virement;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VirementEventHandler {

    private final VirementRepo virementRepo;

    @EventHandler
    public void handleCreateVirementEvent(CreateVirementEvent createVirementEvent) {
        Virement virement = Virement.builder()
                .id(createVirementEvent.id())
                .beneficiereId(createVirementEvent.beneficiereId())
                .date(createVirementEvent.date())
                .desc(createVirementEvent.desc())
                .montant(createVirementEvent.montant())
                .etat(createVirementEvent.etat())
                .type(createVirementEvent.type())
                .ribOfDebitedAccount(createVirementEvent.ribOfDebitedAccount())
                .build();
        virementRepo.save(virement);
    }

}
