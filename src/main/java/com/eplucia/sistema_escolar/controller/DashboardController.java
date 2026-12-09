package com.eplucia.sistema_escolar.controller;

import com.eplucia.sistema_escolar.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final AlunoRepository alunoRepository;
    private final ProfessorRepository professorRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final TurmaRepository turmaRepository;
    private final FuncionarioRepository funcionarioRepository;

    public DashboardController(AlunoRepository alunoRepository, ProfessorRepository professorRepository,
                               DisciplinaRepository disciplinaRepository, TurmaRepository turmaRepository,
                               FuncionarioRepository funcionarioRepository) {
        this.alunoRepository = alunoRepository;
        this.professorRepository = professorRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.turmaRepository = turmaRepository;
        this.funcionarioRepository = funcionarioRepository;
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalAlunos", alunoRepository.count());
        stats.put("totalProfessores", professorRepository.count());
        stats.put("totalDisciplinas", disciplinaRepository.count());
        stats.put("totalTurmas", turmaRepository.count());
        stats.put("totalFuncionarios", funcionarioRepository.count());
        return ResponseEntity.ok(stats);
    }
}
