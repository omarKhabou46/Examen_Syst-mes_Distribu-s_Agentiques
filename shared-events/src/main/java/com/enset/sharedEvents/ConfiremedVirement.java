package com.enset.sharedEvents;

public record ConfiremedVirement(String idVirement, String beneficiereId, String idDebitedAccount, double montant) {
}
