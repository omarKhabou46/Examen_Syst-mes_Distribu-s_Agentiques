package com.enset.sharedEvents;

import com.enset.sharedEvents.enumiration.EtatVirement;
import com.enset.sharedEvents.enumiration.VirementType;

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
