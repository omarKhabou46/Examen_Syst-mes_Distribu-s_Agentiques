package com.enset.beneficiereservice.command.commands;

import com.enset.beneficiereservice.enumiration.PersonneType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateBeneficiereCommand(@TargetAggregateIdentifier String id, String nom, String prenom, String rib, PersonneType type, double solde) {
}
