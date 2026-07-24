package com.digitalheroes.leaddeskmini.service;

import java.util.List;

import com.digitalheroes.leaddeskmini.entity.Lead;

public interface LeadService {
	
	 Lead saveLead(Lead lead);

	    List<Lead> getAllLeads();

	    List<Lead> searchLeads(String name);

	    Lead updateLeadStatus(Long id, String status);

	    Lead getLeadById(Long id);

}
