package com.enset.beneficiereservice.command.controller;

import com.enset.beneficiereservice.command.commands.CreateBeneficiereCommand;
import com.enset.beneficiereservice.command.dtos.BeneficiereRequestDTO;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/beneficiere-service/command")
@RequiredArgsConstructor
public class BeneficiereCommandController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;


    @PostMapping("/create")
    public CompletableFuture<String> createBeneficiere(@RequestBody BeneficiereRequestDTO requestDTO) {
        CompletableFuture<String> res = commandGateway.send(new CreateBeneficiereCommand(
                UUID.randomUUID().toString(),
                requestDTO.nom(),
                requestDTO.prenom(),
                requestDTO.rib(),
                requestDTO.personneType(),
                requestDTO.solde()
        ));
        return res;
    }

    @GetMapping("/events/{beneficiereId}")
    public Stream<?> eventsStream(@PathVariable String beneficiereId) {
        return eventStore.readEvents(beneficiereId).asStream();
    }

    @ExceptionHandler(Exception.class)
    public String handleAllException(Exception e) {
        return "exception : " + e.getMessage();
    }



}
