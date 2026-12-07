package com.enset.beneficiereservice.command.controller;

import com.enset.beneficiereservice.command.commands.CreateBeneficiereCommand;
import com.enset.beneficiereservice.command.dtos.BeneficiereRequestDTO;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/beneficiere-service/command")
@RequiredArgsConstructor
public class BeneficiereCommandController {

    private final CommandGateway commandGateway;


    @PostMapping("/create")
    public CompletableFuture<String> createBeneficiere(@RequestBody BeneficiereRequestDTO requestDTO) {
        CompletableFuture<String> res = commandGateway.send(new CreateBeneficiereCommand(
                UUID.randomUUID().toString(),
                requestDTO.nom(),
                requestDTO.prenom(),
                requestDTO.rib(),
                requestDTO.personneType()
        ));
        return res;
    }


}
