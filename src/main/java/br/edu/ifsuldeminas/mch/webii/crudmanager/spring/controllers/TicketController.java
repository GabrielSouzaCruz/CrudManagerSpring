package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Ticket;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.TechnicianRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.TicketRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.UserRepository;
import jakarta.validation.Valid;

@Controller // Marca a classe como um controller do Spring MVC
public class TicketController {

    @Autowired // Injeta automaticamente o repositório
    private TicketRepository ticketRepository;

    @Autowired
    private TechnicianRepository technicianRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/tickets") // Lista todos os chamados com busca e paginação
    public String listTickets(
            @RequestParam(name = "search", defaultValue = "") String search,
            @PageableDefault(size = 5) Pageable pageable,
            Model model) {

        Page<Ticket> page;
        if (search.isEmpty()) {
            page = ticketRepository.findAllOrderedByUrgency(pageable);
        } else {
            page = ticketRepository.search(search, pageable);
        }
        model.addAttribute("tickets", page);
        model.addAttribute("search", search);
        return "tickets";
    }

    @GetMapping("/tickets/form") // Abre formulário para cadastrar novo chamado
    public String ticketForm(
            @ModelAttribute("ticket") Ticket ticket,
            Model model) {
        model.addAttribute("technicians", technicianRepository.findAll());
        model.addAttribute("users", userRepository.findAll());
        return "ticket_form";
    }

    @PostMapping("/tickets/save") // Salva (cria ou atualiza) um chamado
    public String ticketSave(
            @ModelAttribute("ticket") @Valid Ticket ticket,
            BindingResult errors,
            Model model,
            RedirectAttributes redirect) {

        if (errors.hasErrors()) {
            model.addAttribute("technicians", technicianRepository.findAll());
            model.addAttribute("users", userRepository.findAll());
            return "ticket_form";
        }
        boolean isNew = (ticket.getId() == null);
        ticketRepository.save(ticket);
        redirect.addFlashAttribute("message",
                isNew ? "Chamado aberto com sucesso." : "Chamado alterado com sucesso.");
        redirect.addFlashAttribute("alertType", "success");
        return "redirect:/tickets";
    }

    @GetMapping("/tickets/{id}") // Carrega dados de um chamado para edição
    public String ticketUpdate(
            @PathVariable("id") Integer id,
            Model model) {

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

    @GetMapping("/tickets/delete/{id}") // Exclui um chamado
    public String ticketDelete(
            @PathVariable("id") Integer id,
            RedirectAttributes redirect) {

        Optional<Ticket> ticketOpt = ticketRepository.findById(id);
        if (ticketOpt.isPresent()) {
            ticketRepository.delete(ticketOpt.get());
            redirect.addFlashAttribute("message", "Chamado excluído com sucesso.");
            redirect.addFlashAttribute("alertType", "success");
        } else {
            redirect.addFlashAttribute("message", "Chamado não encontrado.");
            redirect.addFlashAttribute("alertType", "danger");
        }
        return "redirect:/tickets";
    }
}
