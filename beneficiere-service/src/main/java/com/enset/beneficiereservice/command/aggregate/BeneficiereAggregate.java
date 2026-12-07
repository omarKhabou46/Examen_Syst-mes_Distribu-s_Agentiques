package com.enset.beneficiereservice.command.aggregate;

import com.enset.beneficiereservice.command.commands.CreateBeneficiereCommand;
import com.enset.beneficiereservice.command.exception.RibDeBeneficiereNotValid;
import com.enset.beneficiereservice.enumiration.PersonneType;
import com.enset.beneficiereservice.events.CreateBeneficiereEvent;
import com.enset.beneficiereservice.query.command.UpdateBenificereCommand;
import com.enset.sharedEvents.ConfiremedVirement;
import com.enset.sharedEvents.RejectedVirement;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@AllArgsConstructor @NoArgsConstructor
public class BeneficiereAggregate {
    @AggregateIdentifier
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    private PersonneType type;
    private double solde;


    @CommandHandler
    public BeneficiereAggregate(CreateBeneficiereCommand createBeneficiereCommand) {

        if (!isValidRib(createBeneficiereCommand.rib())) {
            throw new RibDeBeneficiereNotValid("this rib is not valid : " + createBeneficiereCommand.rib());
        }

        AggregateLifecycle.apply(new CreateBeneficiereEvent(
                createBeneficiereCommand.id(),
                createBeneficiereCommand.nom(),
                createBeneficiereCommand.prenom(),
                createBeneficiereCommand.rib(),
                createBeneficiereCommand.type(),
                createBeneficiereCommand.solde()
        ));
    }

    @EventSourcingHandler
    public void handle(CreateBeneficiereEvent createBeneficiereEvent) {
        this.id = createBeneficiereEvent.id();
        this.nom = createBeneficiereEvent.nom();
        this.prenom = createBeneficiereEvent.prenom();
        this.rib = createBeneficiereEvent.rib();
        this.type = createBeneficiereEvent.type();
        this.solde = createBeneficiereEvent.solde();
    }


    private boolean isValidRib(String rib) {
        return rib != null && rib.matches("\\d{24}");
    }


    @CommandHandler
    public void handleUpdateBeneficiereCommand(UpdateBenificereCommand updateBenificereCommand) {
        if (solde <= updateBenificereCommand.montant())  {
            AggregateLifecycle.apply(new RejectedVirement(updateBenificereCommand.idVirement()));
            return;
        }
        AggregateLifecycle.apply(new ConfiremedVirement(updateBenificereCommand.idVirement(),
                updateBenificereCommand.beneficiereId(),
                updateBenificereCommand.idDebitedAccount(),
                updateBenificereCommand.montant()));
    }

    @EventSourcingHandler
    public void handle(ConfiremedVirement confiremedVirement) {
        this.id = confiremedVirement.idDebitedAccount();
        this.solde -= confiremedVirement.montant();
    }

}

