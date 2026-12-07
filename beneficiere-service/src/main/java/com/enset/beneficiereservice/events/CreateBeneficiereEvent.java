package com.enset.beneficiereservice.events;

import com.enset.beneficiereservice.enumiration.PersonneType;

public record CreateBeneficiereEvent(String id, String nom, String prenom, String rib, PersonneType type, double solde) {
}
