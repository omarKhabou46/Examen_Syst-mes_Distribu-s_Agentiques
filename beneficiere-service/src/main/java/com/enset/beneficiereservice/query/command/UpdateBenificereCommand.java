package com.enset.beneficiereservice.query.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateBenificereCommand(@TargetAggregateIdentifier String idDebitedAccount, String idVirement, String beneficiereId, double montant) {
}
