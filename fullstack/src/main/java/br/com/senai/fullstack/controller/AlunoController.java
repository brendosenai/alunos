package br.com.senai.fullstack.controller;

import br.com.senai.fullstack.model.Aluno;
import br.com.senai.fullstack.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/alunos")
@CrossOrigin(origins = "*")
public class AlunoController {
    @Autowired
    private AlunoRepository repository;
    @GetMapping
    public List<Aluno> listar() {
        return repository.findAll();
    }
    @PostMapping
    public Aluno salvar(@RequestBody Aluno aluno) {
        return repository.save(aluno);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Aluno> atualizar(@PathVariable Long id, @RequestBody Aluno novo) {
        return repository.findById(id)
                .map(aluno -> {
                    aluno.setNome(novo.getNome());
                    aluno.setCurso(novo.getCurso());
                    return ResponseEntity.ok(repository.save(aluno));  })
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}