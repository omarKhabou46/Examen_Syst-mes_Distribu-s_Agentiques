package com.enset.beneficiereservice.command.dtos;

import com.enset.beneficiereservice.enumiration.PersonneType;

public record BeneficiereRequestDTO(String nom, String prenom, String rib, PersonneType personneType, double solde) {
}
