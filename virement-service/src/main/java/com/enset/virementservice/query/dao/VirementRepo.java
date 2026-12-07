package com.enset.virementservice.query.dao;

import com.enset.virementservice.query.entity.Virement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VirementRepo extends JpaRepository<Virement, String> {
}
