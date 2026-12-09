package com.eplucia.sistema_escolar.repository;
import com.eplucia.sistema_escolar.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

}
