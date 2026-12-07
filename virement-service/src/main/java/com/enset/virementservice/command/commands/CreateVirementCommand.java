package com.enset.virementservice.command.commands;

import com.enset.virementservice.enumiration.EtatVirement;
import com.enset.virementservice.enumiration.VirementType;

import java.time.LocalDateTime;

public record CreateVirementCommand(String id,
                                    String beneficiereId,
                                    String ribOfDebitedAccount,
                                    double montant,
                                    String desc,
                                    LocalDateTime date,
                                    VirementType type,
                                    EtatVirement etat) {
}
