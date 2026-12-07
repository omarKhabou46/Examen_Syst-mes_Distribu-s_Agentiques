package com.enset.beneficiereservice.query.entity;

import com.enset.beneficiereservice.enumiration.PersonneType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@AllArgsConstructor @NoArgsConstructor
@Setter @Getter @Builder
public class Beneficiere {
    @Id
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    @Enumerated(value = EnumType.STRING)
    private PersonneType type;
    private double solde;
}
