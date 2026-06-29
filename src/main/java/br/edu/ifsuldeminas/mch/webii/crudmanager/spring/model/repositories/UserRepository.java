package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.User;

@Repository // Indica que é um repositório Spring
public interface UserRepository extends JpaRepository<User, Integer> {

	Optional<User> findByEmail(String email); // Busca usuário por email (usado no login)

	@Query("SELECT u FROM usuarios u WHERE LOWER(u.name) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%'))") // Busca por nome ou email
	Page<User> search(@Param("search") String search, Pageable pageable);

}
