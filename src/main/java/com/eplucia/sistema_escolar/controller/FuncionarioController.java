package com.eplucia.sistema_escolar.controller;

import com.eplucia.sistema_escolar.model.Funcionario;
import com.eplucia.sistema_escolar.repository.FuncionarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    private final FuncionarioRepository repository;

    // O Spring injeta o Repository automaticamente.
    public FuncionarioController(FuncionarioRepository repository) {
        this.repository = repository;
    }

    // READ: lista todos os funcionario.
    @GetMapping
    public List<Funcionario> listar() {
        return repository.findAll();
    }

    // READ: busca um funcionario pelo ID.
    @GetMapping("/{id}")
    public ResponseEntity<Funcionario> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    // CREATE: cadastra um funcionario.
    @PostMapping
    public ResponseEntity<Funcionario> cadastrar(@RequestBody
                                               Funcionario funcionario) {
        funcionario.setId(null);

        Funcionario funcionarioSalvo = repository.save(funcionario);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(funcionarioSalvo);
    }

    // UPDATE: atualiza os dados de um funcionario existente.
    @PutMapping("/{id}")
    public ResponseEntity<Funcionario> atualizar(
            @PathVariable Long id,
            @RequestBody Funcionario dados) {

        return repository.findById(id)
                .map(funcionario -> {
                    funcionario.setNome(dados.getNome());
                    funcionario.setEmail(dados.getEmail());
                    funcionario.setCargo(dados.getCargo());
                    funcionario.setSalario(dados.getSalario());

                    Funcionario atualizado = repository.save(funcionario);

                    return ResponseEntity.ok(atualizado);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE: exclui um funcionario pelo ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
