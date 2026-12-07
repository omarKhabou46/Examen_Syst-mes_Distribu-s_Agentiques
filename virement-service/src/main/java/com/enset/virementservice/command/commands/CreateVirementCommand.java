package com.enset.virementservice.command.commands;

//import com.enset.virementservice.enumiration.EtatVirement;
//import com.enset.virementservice.enumiration.VirementType;
import com.enset.sharedEvents.enumiration.EtatVirement;
import com.enset.sharedEvents.enumiration.VirementType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;

public record CreateVirementCommand(@TargetAggregateIdentifier String id,
                                    String beneficiereId,
                                    String ribOfDebitedAccount,
                                    double montant,
                                    String desc,
                                    LocalDateTime date,
                                    VirementType type,
                                    EtatVirement etat) {
}
