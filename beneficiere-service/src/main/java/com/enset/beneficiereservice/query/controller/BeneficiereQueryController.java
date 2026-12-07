package com.enset.beneficiereservice.query.controller;


import com.enset.beneficiereservice.query.dtos.AllBeneficiereDTO;
import com.enset.beneficiereservice.query.entity.Beneficiere;
import com.enset.beneficiereservice.query.queries.GetAllBeneficiereQuery;
import com.enset.beneficiereservice.query.queries.GetBeneficiereByIdQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/beneficiere/{id}")
    public CompletableFuture<Beneficiere> getById(@PathVariable String id) {
        CompletableFuture<Beneficiere> query = queryGateway.query(new GetBeneficiereByIdQuery(id), Beneficiere.class);
        return query;
    }

    @ExceptionHandler(Exception.class)
    public String handleAllException(Exception e) {
        return "exception : " + e.getMessage();
    }

}
