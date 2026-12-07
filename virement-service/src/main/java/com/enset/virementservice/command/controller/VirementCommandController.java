package com.enset.virementservice.command.controller;

import com.enset.sharedEvents.enumiration.EtatVirement;
import com.enset.virementservice.command.commands.CreateVirementCommand;
import com.enset.virementservice.command.dtos.VirementRequestDTO;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/virement-service/command")
@RequiredArgsConstructor
public class VirementCommandController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;


    @PostMapping("/create")
    public CompletableFuture<String> createVirement(@RequestBody VirementRequestDTO virementRequestDTO) {

        CompletableFuture<String> send = commandGateway.send(new CreateVirementCommand(
                UUID.randomUUID().toString(),
                virementRequestDTO.beneficiereId(),
                virementRequestDTO.ribOfDebitedAccount(),
                virementRequestDTO.montant(),
                virementRequestDTO.desc(),
                LocalDateTime.now(),
                virementRequestDTO.type(),
                EtatVirement.PENDING
        ));
        return send;
    }


    @GetMapping("/events/{virementId}")
    public Stream<?> eventsStream(@PathVariable String virementId) {
        return eventStore.readEvents(virementId).asStream();
    }

    @ExceptionHandler(Exception.class)
    public String handleAllException(Exception e) {
        return "exception : " + e.getMessage();
    }


}
