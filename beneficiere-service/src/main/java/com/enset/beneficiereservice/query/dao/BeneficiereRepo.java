package com.enset.beneficiereservice.query.dao;

import com.enset.beneficiereservice.query.entity.Beneficiere;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiereRepo extends JpaRepository<Beneficiere, String> {
    Beneficiere findByRib(String rib);
}
