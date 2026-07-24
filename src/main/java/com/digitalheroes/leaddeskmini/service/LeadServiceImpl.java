package com.digitalheroes.leaddeskmini.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalheroes.leaddeskmini.entity.Lead;
import com.digitalheroes.leaddeskmini.repository.LeadRepository;

@Service
public class LeadServiceImpl implements LeadService {

    @Autowired
    private LeadRepository leadRepository;

    @Override
    public Lead saveLead(Lead lead) {
        return leadRepository.save(lead);
    }

    @Override
    public List<Lead> getAllLeads() {
        return leadRepository.findAll();
    }

    @Override
    public List<Lead> searchLeads(String name) {
        return leadRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public Lead getLeadById(Long id) {
        return leadRepository.findById(id).orElse(null);
    }

    @Override
    public Lead updateLeadStatus(Long id, String status) {
        Lead lead = leadRepository.findById(id).orElse(null);

        if (lead != null) {
            lead.setStatus(status);
            return leadRepository.save(lead);
        }

        return null;
    }
}