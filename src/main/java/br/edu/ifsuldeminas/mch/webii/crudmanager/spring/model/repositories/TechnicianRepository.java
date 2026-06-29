package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Technician;

@Repository
public interface TechnicianRepository extends JpaRepository<Technician, Integer> {

	@Query("SELECT t FROM Technician t WHERE LOWER(t.name) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(t.email) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(t.specialty) LIKE LOWER(CONCAT('%', :search, '%'))") // Busca por nome, email ou especialidade
	Page<Technician> search(@Param("search") String search, Pageable pageable);

}
