package main.java.com.example.academico.controller;

import com.example.academico.model.Curso;
import com.example.academico.repository.CursoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {
    private final CursoRepository repo;
    public CursoController(CursoRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Curso> listar() { return repo.findAll(); }

    @PostMapping
    public ResponseEntity<Curso> criar(@RequestBody Curso c) {
        Curso saved = repo.save(c);
        return ResponseEntity.created(URI.create("/api/cursos/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> atualizar(@PathVariable Long id, @RequestBody Curso c) {
        return repo.findById(id).map(existing -> {
            existing.setNome(c.getNome());
            existing.setCargaHoraria(c.getCargaHoraria());
            repo.save(existing);
            return ResponseEntity.ok(existing);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
