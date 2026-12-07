package com.enset.virementservice.command.aggregate;

import com.enset.sharedEvents.CreateVirementEvent;
import com.enset.sharedEvents.enumiration.EtatVirement;
import com.enset.virementservice.command.commands.CreateVirementCommand;
import com.enset.virementservice.command.exception.VirementIsNotValid;
//import com.enset.virementservice.enumiration.EtatVirement;
//import com.enset.virementservice.events.CreateVirementEvent;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@RequiredArgsConstructor
public class VirementAggregate {

    @AggregateIdentifier
    private String id;
    private EtatVirement etatVirement;

    @CommandHandler
    public VirementAggregate(CreateVirementCommand createVirementCommand) {

        if (!isValidVirement(createVirementCommand.montant())) {
            throw new VirementIsNotValid("virement with id " + createVirementCommand.id() + " is not valid ");
        }

        AggregateLifecycle.apply(new CreateVirementEvent(
                createVirementCommand.id(),
                createVirementCommand.beneficiereId(),
                createVirementCommand.ribOfDebitedAccount(),
                createVirementCommand.montant(),
                createVirementCommand.desc(),
                createVirementCommand.date(),
                createVirementCommand.type(),
                createVirementCommand.etat()
        ));
    }

    private boolean isValidVirement(double montant) {
        return montant > 100;
    }

    @EventSourcingHandler
    public void handle(CreateVirementEvent createVirementEvent) {
        this.id = createVirementEvent.id();
        this.etatVirement = createVirementEvent.etat();
    }


}
