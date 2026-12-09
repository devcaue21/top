package com.eplucia.sistema_escolar.repository;

// O Spring Data JPA fornee operações do DB prontas

import com.eplucia.sistema_escolar.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;



public interface AlunoRepository extends JpaRepository<Aluno, Long> {

}
