package com.digitalheroes.leaddeskmini.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.digitalheroes.leaddeskmini.entity.Lead;

@Repository
public interface LeadRepository extends JpaRepository<Lead, Long> {
	
	List<Lead>findByNameContainingIgnoreCase(String name);

}
