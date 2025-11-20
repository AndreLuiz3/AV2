package main.java.com.example.academico.service;

import com.example.academico.model.Aluno;
import com.example.academico.model.Curso;
import com.example.academico.repository.AlunoRepository;
import com.example.academico.repository.CursoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final AlunoRepository ar;
    private final CursoRepository cr;

    public DataLoader(AlunoRepository ar, CursoRepository cr) { this.ar = ar; this.cr = cr; }

    @Override
    public void run(String... args) throws Exception {
        Curso c1 = new Curso(); c1.setNome("Engenharia de Software"); c1.setCargaHoraria(360);
        Curso c2 = new Curso(); c2.setNome("Design Digital"); c2.setCargaHoraria(240);
        cr.save(c1); cr.save(c2);

        Aluno a1 = new Aluno(); a1.setNome("Andy Blackthorne"); a1.setEmail("andy@example.com"); a1.setMatricula("2025001");
        a1.getCursos().add(c1);
        ar.save(a1);
    }
}
