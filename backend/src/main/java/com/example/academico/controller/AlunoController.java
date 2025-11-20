package main.java.com.example.academico.controller;

import com.example.academico.dto.AlunoDTO;
import com.example.academico.model.Aluno;
import com.example.academico.model.Curso;
import com.example.academico.repository.AlunoRepository;
import com.example.academico.repository.CursoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/alunos")
public class AlunoController {

    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;

    public AlunoController(AlunoRepository ar, CursoRepository cr) {
        this.alunoRepository = ar;
        this.cursoRepository = cr;
    }

    @GetMapping
    public List<Aluno> listar() {
        return alunoRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Aluno> criar(@RequestBody AlunoDTO dto) {
        Aluno a = new Aluno();
        a.setNome(dto.nome);
        a.setEmail(dto.email);
        a.setMatricula(dto.matricula);
        if (dto.cursos != null) {
            Set<Curso> cursos = dto.cursos.stream().map(id ->
                    cursoRepository.findById(id).orElse(null)
            ).filter(c -> c != null).collect(Collectors.toSet());
            a.setCursos(cursos);
        }
        Aluno saved = alunoRepository.save(a);
        return ResponseEntity.created(URI.create("/api/alunos/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aluno> atualizar(@PathVariable Long id, @RequestBody AlunoDTO dto) {
        Optional<Aluno> opt = alunoRepository.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Aluno a = opt.get();
        a.setNome(dto.nome);
        a.setEmail(dto.email);
        a.setMatricula(dto.matricula);
        if (dto.cursos != null) {
            Set<Curso> cursos = dto.cursos.stream().map(cid ->
                    cursoRepository.findById(cid).orElse(null)
            ).filter(c -> c != null).collect(Collectors.toSet());
            a.setCursos(cursos);
        }
        alunoRepository.save(a);
        return ResponseEntity.ok(a);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aluno> buscar(@PathVariable Long id) {
        return alunoRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!alunoRepository.existsById(id)) return ResponseEntity.notFound().build();
        alunoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}