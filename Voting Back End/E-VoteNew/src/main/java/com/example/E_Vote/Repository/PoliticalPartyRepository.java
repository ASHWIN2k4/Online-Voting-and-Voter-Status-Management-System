package com.example.E_Vote.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.E_Vote.Entity.PoliticalPartyEntity;

public interface PoliticalPartyRepository extends JpaRepository<PoliticalPartyEntity, Integer>{
	 boolean existsByPartyName(String partyName);
}
