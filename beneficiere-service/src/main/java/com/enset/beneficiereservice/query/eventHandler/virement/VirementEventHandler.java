package com.enset.beneficiereservice.query.eventHandler.virement;

import com.enset.beneficiereservice.query.command.UpdateBenificereCommand;
import com.enset.beneficiereservice.query.dao.BeneficiereRepo;
import com.enset.beneficiereservice.query.entity.Beneficiere;
import com.enset.sharedEvents.CreateVirementEvent;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VirementEventHandler {

    private final CommandGateway commandGateway;
    private final BeneficiereRepo beneficiereRepo;

    @EventHandler
    public void handleCreateVirementEvent(CreateVirementEvent createVirementEvent) {

        Beneficiere debitedAccount = beneficiereRepo.findByRib((createVirementEvent.ribOfDebitedAccount()));

        System.out.println("id : " + createVirementEvent.id());
        commandGateway.send(new UpdateBenificereCommand(
                debitedAccount.getId(),
                createVirementEvent.id(),
                createVirementEvent.beneficiereId(),
                createVirementEvent.montant()
        ));
    }

}
