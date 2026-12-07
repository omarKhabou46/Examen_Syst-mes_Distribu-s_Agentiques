package com.enset.virementservice.command.dtos;



import com.enset.sharedEvents.enumiration.EtatVirement;
import com.enset.sharedEvents.enumiration.VirementType;

import java.time.LocalDateTime;

public record VirementRequestDTO(String beneficiereId,
                                 String ribOfDebitedAccount,
                                 double montant,
                                 String desc,
                                 LocalDateTime date,
                                 VirementType type,
                                 EtatVirement etat
                                 ) {
}
