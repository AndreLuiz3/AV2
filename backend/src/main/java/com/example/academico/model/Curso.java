package main.java.com.example.academico.model;


import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;


@Entity
public class Curso {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String nome;
private Integer cargaHoraria;


@ManyToMany(mappedBy = "cursos")
private Set<Aluno> alunos = new HashSet<>();


// getters e setters
public Long getId() { return id; }
public void setId(Long id) { this.id = id; }
public String getNome() { return nome; }
public void setNome(String nome) { this.nome = nome; }
public Integer getCargaHoraria() { return cargaHoraria; }
public void setCargaHoraria(Integer cargaHoraria) { this.cargaHoraria = cargaHoraria; }
public Set<Aluno> getAlunos() { return alunos; }
public void setAlunos(Set<Aluno> alunos) { this.alunos = alunos; }
}