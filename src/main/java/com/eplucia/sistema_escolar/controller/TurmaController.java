package com.eplucia.sistema_escolar.controller;

import com.eplucia.sistema_escolar.model.Turma;
import com.eplucia.sistema_escolar.repository.AlunoRepository;
import com.eplucia.sistema_escolar.repository.DisciplinaRepository;
import com.eplucia.sistema_escolar.repository.ProfessorRepository;
import com.eplucia.sistema_escolar.repository.TurmaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/turmas")
public class TurmaController {

    private final TurmaRepository turmaRepository;
    private final AlunoRepository alunoRepository;
    private final ProfessorRepository professorRepository;
    private final DisciplinaRepository disciplinaRepository;

    public TurmaController(TurmaRepository turmaRepository, AlunoRepository alunoRepository,
                           ProfessorRepository professorRepository, DisciplinaRepository disciplinaRepository) {
        this.turmaRepository = turmaRepository;
        this.alunoRepository = alunoRepository;
        this.professorRepository = professorRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    @GetMapping
    public List<Turma> listar() {
        return turmaRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Turma> buscarPorId(@PathVariable Long id) {
        return turmaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Turma> cadastrar(@RequestBody Turma turma) {
        turma.setId(null);
        Turma salva = turmaRepository.save(turma);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Turma> atualizar(@PathVariable Long id, @RequestBody Turma dados) {
        return turmaRepository.findById(id)
                .map(turma -> {
                    turma.setNome(dados.getNome());
                    turma.setPeriodo(dados.getPeriodo());
                    turma.setSala(dados.getSala());
                    Turma atualizada = turmaRepository.save(turma);
                    return ResponseEntity.ok(atualizada);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!turmaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        turmaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Vínculos
    @PostMapping("/{turmaId}/alunos/{alunoId}")
    public ResponseEntity<Turma> adicionarAluno(@PathVariable Long turmaId, @PathVariable Long alunoId) {
        var turmaOpt = turmaRepository.findById(turmaId);
        var alunoOpt = alunoRepository.findById(alunoId);
        if (turmaOpt.isPresent() && alunoOpt.isPresent()) {
            var turma = turmaOpt.get();
            turma.getAlunos().add(alunoOpt.get());
            return ResponseEntity.ok(turmaRepository.save(turma));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{turmaId}/alunos/{alunoId}")
    public ResponseEntity<Turma> removerAluno(@PathVariable Long turmaId, @PathVariable Long alunoId) {
        var turmaOpt = turmaRepository.findById(turmaId);
        var alunoOpt = alunoRepository.findById(alunoId);
        if (turmaOpt.isPresent() && alunoOpt.isPresent()) {
            var turma = turmaOpt.get();
            turma.getAlunos().remove(alunoOpt.get());
            return ResponseEntity.ok(turmaRepository.save(turma));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/{turmaId}/professores/{professorId}")
    public ResponseEntity<Turma> adicionarProfessor(@PathVariable Long turmaId, @PathVariable Long professorId) {
        var turmaOpt = turmaRepository.findById(turmaId);
        var profOpt = professorRepository.findById(professorId);
        if (turmaOpt.isPresent() && profOpt.isPresent()) {
            var turma = turmaOpt.get();
            turma.getProfessores().add(profOpt.get());
            return ResponseEntity.ok(turmaRepository.save(turma));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{turmaId}/professores/{professorId}")
    public ResponseEntity<Turma> removerProfessor(@PathVariable Long turmaId, @PathVariable Long professorId) {
        var turmaOpt = turmaRepository.findById(turmaId);
        var profOpt = professorRepository.findById(professorId);
        if (turmaOpt.isPresent() && profOpt.isPresent()) {
            var turma = turmaOpt.get();
            turma.getProfessores().remove(profOpt.get());
            return ResponseEntity.ok(turmaRepository.save(turma));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/{turmaId}/disciplinas/{disciplinaId}")
    public ResponseEntity<Turma> adicionarDisciplina(@PathVariable Long turmaId, @PathVariable Long disciplinaId) {
        var turmaOpt = turmaRepository.findById(turmaId);
        var discOpt = disciplinaRepository.findById(disciplinaId);
        if (turmaOpt.isPresent() && discOpt.isPresent()) {
            var turma = turmaOpt.get();
            turma.getDisciplinas().add(discOpt.get());
            return ResponseEntity.ok(turmaRepository.save(turma));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{turmaId}/disciplinas/{disciplinaId}")
    public ResponseEntity<Turma> removerDisciplina(@PathVariable Long turmaId, @PathVariable Long disciplinaId) {
        var turmaOpt = turmaRepository.findById(turmaId);
        var discOpt = disciplinaRepository.findById(disciplinaId);
        if (turmaOpt.isPresent() && discOpt.isPresent()) {
            var turma = turmaOpt.get();
            turma.getDisciplinas().remove(discOpt.get());
            return ResponseEntity.ok(turmaRepository.save(turma));
        }
        return ResponseEntity.notFound().build();
    }
}
