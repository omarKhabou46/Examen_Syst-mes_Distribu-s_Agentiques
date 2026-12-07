package com.enset.virementservice.command.exception;

public class VirementIsNotValid extends RuntimeException {
    public VirementIsNotValid(String message) {
        super(message);
    }
}
