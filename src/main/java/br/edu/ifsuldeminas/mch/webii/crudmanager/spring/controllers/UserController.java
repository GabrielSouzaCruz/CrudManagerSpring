package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Address;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Ticket;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.User;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.AdrressRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.TicketRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.UserRepository;
import jakarta.validation.Valid;

@Controller // Marca a classe como um controller do Spring MVC
public class UserController {

	@Autowired // Injeta automaticamente o repositório
	private UserRepository userRepository;

	@Autowired
	private AdrressRepository addressRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private TicketRepository ticketRepository;

	@GetMapping("/users") // Lista todos os usuários com busca e paginação
	public String listUsers(
			@RequestParam(name = "search", defaultValue = "") String search, // Parâmetro opcional de busca
			@PageableDefault(size = 5, sort = "name") Pageable pageable, // Paginação: 5 itens/página, ordenado por nome
			Model model) {

		Page<User> page;
		if (search.isEmpty()) {
			page = userRepository.findAll(pageable);
		} else {
			page = userRepository.search(search, pageable);
		}
		model.addAttribute("usuarios", page);
		model.addAttribute("search", search);

		return "users.html";
	}

	@GetMapping("/users/form") // Abre o formulário para cadastrar novo usuário
	public String userForm(@ModelAttribute("user") User user) {
		return "user_form";
	}

	@PostMapping("/users/save") // Salva (cria ou atualiza) um usuário
	public String userSave(
			@ModelAttribute("user") @Valid User user, // Vincula e valida os dados do formulário
			BindingResult errors, // Captura erros de validação
			RedirectAttributes redirect) {

		boolean isNew = (user.getId() == null);

		if (isNew && (user.getPassword() == null || user.getPassword().isEmpty())) {
			errors.rejectValue("password", "", "A senha do usuário não pode ser vazia.");
		}

		if (errors.hasErrors())
			return "user_form";

		if (isNew) {
			user.setPassword(passwordEncoder.encode(user.getPassword()));
		} else if (user.getPassword() == null || user.getPassword().isEmpty()) {
			User existing = userRepository.findById(user.getId()).orElse(null);
			if (existing != null) {
				user.setPassword(existing.getPassword());
			}
		} else {
			user.setPassword(passwordEncoder.encode(user.getPassword()));
		}
		addressRepository.save(user.getAddress());
		addressRepository.flush();
		userRepository.save(user);

		redirect.addFlashAttribute("message",
				isNew ? "Usuário cadastrado com sucesso." : "Usuário alterado com sucesso.");
		redirect.addFlashAttribute("alertType", "success");
		return "redirect:/users";
	}

	@GetMapping("/users/{id}") // Carrega os dados de um usuário para edição
	public String userUpdate(
			@PathVariable("id") Integer id, // Captura o ID da URL
			Model model) {

		Optional<User> userOpt = userRepository.findById(id);

		User user = null;
		if (userOpt.isPresent()) {
			user = userOpt.get();
			user.setPassword("");
		}

		model.addAttribute("user", user);

		return "user_form";
	}

	@GetMapping("/users/delete/{id}") // Exclui um usuário (bloqueia se tiver chamados)
	public String userDelete(
			@PathVariable("id") Integer id,
			RedirectAttributes redirect) {

		Optional<User> userOpt = userRepository.findById(id);

		if (userOpt.isPresent()) {
			User user = userOpt.get();
			Address address = user.getAddress();

			List<Ticket> tickets = ticketRepository.findByUserId(id);
			if (!tickets.isEmpty()) {
				redirect.addFlashAttribute("blocked", true);
				redirect.addFlashAttribute("blockMessage",
						"Não é possível excluir \"" + user.getName()
								+ "\" pois existem chamados vinculados a este usuário. Exclua os chamados antes.");
				return "redirect:/tickets";
			}

			userRepository.delete(user);
			addressRepository.delete(address);
			redirect.addFlashAttribute("message", "Usuário excluído com sucesso.");
			redirect.addFlashAttribute("alertType", "success");
		} else {
			redirect.addFlashAttribute("message", "Usuário não encontrado.");
			redirect.addFlashAttribute("alertType", "danger");
		}

		return "redirect:/users";
	}
}
