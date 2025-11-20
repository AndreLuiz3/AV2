-- seeds para H2
INSERT INTO CURSO (id, nome, carga_horaria) VALUES (1, 'Engenharia de Software', 360);
INSERT INTO CURSO (id, nome, carga_horaria) VALUES (2, 'Design Digital', 240);
INSERT INTO ALUNO (id, nome, email, matricula) VALUES (1, 'Andy Blackthorne', 'andy@example.com', '2025001');
-- relacionamento aluno_curso será gerenciado pela app (JPA)
