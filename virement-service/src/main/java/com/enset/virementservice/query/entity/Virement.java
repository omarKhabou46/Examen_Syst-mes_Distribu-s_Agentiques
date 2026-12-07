package com.enset.virementservice.query.entity;

import com.enset.sharedEvents.enumiration.EtatVirement;
import com.enset.sharedEvents.enumiration.VirementType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor @NoArgsConstructor
@Setter @Getter @Builder
public class Virement {
    @Id
    private String id;
    private String beneficiereId;
    private String ribOfDebitedAccount;
    private double montant;
    private String desc;
    private LocalDateTime date;
    @Enumerated(value = EnumType.STRING)
    private VirementType type;
    @Enumerated(value = EnumType.STRING)
    private EtatVirement etat;
}
