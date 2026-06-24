package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Ticket;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Integer> {

	@Query("SELECT t FROM Ticket t WHERE LOWER(t.title) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(t.description) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(t.status) LIKE LOWER(CONCAT('%', :search, '%'))")
	Page<Ticket> search(@Param("search") String search, Pageable pageable);

	List<Ticket> findByUserId(Integer userId);

	List<Ticket> findByTechnicianId(Integer technicianId);
	
}