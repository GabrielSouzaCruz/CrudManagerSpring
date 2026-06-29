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

	@Query("SELECT t FROM Ticket t ORDER BY CASE t.urgency WHEN 'Alta' THEN 0 WHEN 'Média' THEN 1 WHEN 'Baixa' THEN 2 ELSE 3 END") // Ordena por urgência: Alta → Média → Baixa
	Page<Ticket> findAllOrderedByUrgency(Pageable pageable);

	@Query("SELECT t FROM Ticket t WHERE LOWER(t.title) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(t.description) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(t.status) LIKE LOWER(CONCAT('%', :search, '%')) ORDER BY CASE t.urgency WHEN 'Alta' THEN 0 WHEN 'Média' THEN 1 WHEN 'Baixa' THEN 2 ELSE 3 END") // Busca por título/descrição/status, ordenado por urgência
	Page<Ticket> search(@Param("search") String search, Pageable pageable);

	List<Ticket> findByUserId(Integer userId); // Busca chamados de um usuário
	List<Ticket> findByTechnicianId(Integer technicianId); // Busca chamados de um técnico

}
