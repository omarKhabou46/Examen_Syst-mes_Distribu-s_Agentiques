package com.enset.beneficiereservice.query.controller;


import com.enset.beneficiereservice.query.dtos.AllBeneficiereDTO;
import com.enset.beneficiereservice.query.queries.GetAllBeneficiereQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/beneficiere-service/query")
@RequiredArgsConstructor
public class BeneficiereQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<AllBeneficiereDTO> getAll() {
        CompletableFuture<AllBeneficiereDTO> query = queryGateway.query(new GetAllBeneficiereQuery(), AllBeneficiereDTO.class);
        return query;
    }

}
