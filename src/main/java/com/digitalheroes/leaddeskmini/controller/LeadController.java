package com.digitalheroes.leaddeskmini.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.digitalheroes.leaddeskmini.entity.Lead;
import com.digitalheroes.leaddeskmini.service.LeadService;

@Controller
public class LeadController {

    @Autowired
    private LeadService leadService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("lead", new Lead());
        return "index";
    }

    @PostMapping("/saveLead")
    public String saveLead(@ModelAttribute Lead lead, RedirectAttributes redirectAttributes ) {
    
        leadService.saveLead(lead);
        redirectAttributes.addFlashAttribute("success","Lead submitted successfully!");
        return "redirect:/";
    }

    @GetMapping("/admin")
    public String admin(Model model) {
        model.addAttribute("leads", leadService.getAllLeads());
        return "admin";
    }

    @GetMapping("/search")
    public String search(@RequestParam String name, Model model) {
        model.addAttribute("leads", leadService.searchLeads(name));
        return "admin";
    }

    @PostMapping("/updateStatus")
    public String updateStatus(@RequestParam Long id,
                               @RequestParam String status) {
        leadService.updateLeadStatus(id, status);
        return "redirect:/admin";
    }
    @GetMapping("/login")
    public String login() {
    	return "login";
    }
}