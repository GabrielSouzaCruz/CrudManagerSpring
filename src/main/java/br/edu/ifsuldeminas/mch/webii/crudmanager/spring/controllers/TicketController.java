package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Technician;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Ticket;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.User;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.TechnicianRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.TicketRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.UserRepository;
import jakarta.validation.Valid;

@Controller
public class TicketController {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private TechnicianRepository technicianRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/tickets")
    public String listTickets(Model model) {
        List<Ticket> tickets = ticketRepository.findAll();
        model.addAttribute("tickets", tickets);
        return "tickets";
    }

    @GetMapping("/tickets/form")
    public String ticketForm(@ModelAttribute("ticket") Ticket ticket, Model model) {
        model.addAttribute("technicians", technicianRepository.findAll());
        model.addAttribute("users", userRepository.findAll());
        return "ticket_form";
    }

    @PostMapping("/tickets/save")
    public String ticketSave(@ModelAttribute("ticket") @Valid Ticket ticket, BindingResult errors, Model model) {
        if (errors.hasErrors()) {
            model.addAttribute("technicians", technicianRepository.findAll());
            model.addAttribute("users", userRepository.findAll());
            return "ticket_form";
        }
        ticketRepository.save(ticket);
        return "redirect:/tickets";
    }

    @GetMapping("/tickets/{id}")
    public String ticketUpdate(@PathVariable("id") Integer id, Model model) {
        Optional<Ticket> ticketOpt = ticketRepository.findById(id);
        Ticket ticket = null;
        if (ticketOpt.isPresent()) {
            ticket = ticketOpt.get();
        }
        model.addAttribute("ticket", ticket);
        model.addAttribute("technicians", technicianRepository.findAll());
        model.addAttribute("users", userRepository.findAll());
        return "ticket_form";
    }

    @GetMapping("/tickets/delete/{id}")
    public String ticketDelete(@PathVariable("id") Integer id) {
        Optional<Ticket> ticketOpt = ticketRepository.findById(id);
        if (ticketOpt.isPresent()) {
            ticketRepository.delete(ticketOpt.get());
        }
        return "redirect:/tickets";
    }
}