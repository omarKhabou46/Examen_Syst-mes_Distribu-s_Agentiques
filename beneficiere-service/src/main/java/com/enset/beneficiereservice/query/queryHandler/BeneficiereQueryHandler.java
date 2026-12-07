package com.enset.beneficiereservice.query.queryHandler;

import com.enset.beneficiereservice.query.dao.BeneficiereRepo;
import com.enset.beneficiereservice.query.dtos.AllBeneficiereDTO;
import com.enset.beneficiereservice.query.entity.Beneficiere;
import com.enset.beneficiereservice.query.queries.GetAllBeneficiereQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BeneficiereQueryHandler {

    private final BeneficiereRepo beneficiereRepo;

    @QueryHandler
    public AllBeneficiereDTO handleGetAllBeneficiereQuery(GetAllBeneficiereQuery getAllBeneficiereQuery) {
        List<Beneficiere> all = beneficiereRepo.findAll();
        return new AllBeneficiereDTO(all);
    }
}

