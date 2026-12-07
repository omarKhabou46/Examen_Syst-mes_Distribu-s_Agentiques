package com.enset.virementservice.events;

import com.enset.virementservice.enumiration.EtatVirement;
import com.enset.virementservice.enumiration.VirementType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;

public record CreateVirementEvent(String id,
                                  String beneficiereId,
                                  String ribOfDebitedAccount,
                                  double montant,
                                  String desc,
                                  LocalDateTime date,
                                  VirementType type,
                                  EtatVirement etat) {
}
