# 🎓 Sistema Acadêmico — Spring Boot 3 + React + Docker
Projeto desenvolvido para a Prática Avaliativa (AV2):

✔ CRUD completo para Alunos e Cursos  
✔ Relacionamento N:N  
✔ Segurança com JWT  
✔ Swagger (Documentação da API)  
✔ Actuator + Prometheus + Grafana  
✔ Testes de carga com JMeter  
✔ Frontend React + Vite  
✔ Deploy (Render + Vercel)

---

# 📁 Estrutura do Projeto

```
APP/
├── backend/
│   ├── load-tests/
│   │   └── academico_load_test.jmx
│   ├── pom.xml
│   ├── README.md
│   └── src/
│       ├── main/java/com/example/academico/
│       │   ├── AcademicoApplication.java
│       │   ├── config/ (JWT, Security)
│       │   ├── controller/
│       │   ├── dto/
│       │   ├── model/
│       │   ├── repository/
│       │   ├── service/
│       │   └── util/ (JwtUtil)
│       ├── main/resources/
│       │   ├── application.yml
│       │   ├── prometheus.yml
│       │   └── data.sql
│       └── test/java/com/example/academico/
│           └── AlunoControllerTest.java
│
├── docker/
│   ├── docker-compose.yml
│   └── prometheus.yml
│
└── frontend/
    ├── index.html
    ├── package.json
    ├── vite.config.js
    └── src/
        ├── api.js
        ├── App.jsx
        ├── pages/
        ├── components/
        └── styles/
```

---

# 🛠 Tecnologias Utilizadas

### **Backend**
- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Spring Security (JWT)
- Springdoc OpenAPI (Swagger)
- H2 Database
- Actuator
- Maven

### **Monitoramento**
- Prometheus
- Grafana
- Micrometer

### **Frontend**
- React
- Vite
- CSS puro

### **Testes**
- JUnit
- MockMvc
- JMeter (arquivo: `backend/load-tests/academico_load_test.jmx`)

---

# ▶ Como Rodar o Projeto

## 🔹 1) Rodar o Backend

Dentro da pasta:

```
cd APP/backend
mvn spring-boot:run
```

A API abrirá em:

➡ http://localhost:8080

---

## 🔹 2) Rodar o Frontend

```
cd APP/frontend
npm install
npm run dev
```

Acesse:

➡ http://localhost:5173

---

## 🔹 3) Rodar Monitoramento (Prometheus + Grafana)

```
cd APP/docker
docker-compose up -d
```

Acesse:

| Serviço | URL | Login |
|--------|-----|--------|
| Prometheus | http://localhost:9090 | — |
| Grafana | http://localhost:3000 | admin / admin |
| Métricas Actuator | http://localhost:8080/actuator/prometheus | — |

---

# 🔐 Autenticação (JWT)

O login é feito via:

```
POST /auth/login
{
  "username": "admin",
  "password": "admin123"
}
```

O backend responde:

```
{
  "token": "eyJhbGciOiJIUzI1..."
}
```

Usar o token assim:

```
Authorization: Bearer SEU_TOKEN
```

---

# 📚 Documentação da API (Swagger)

Disponível em:

➡ http://localhost:8080/swagger-ui/index.html

---

# 📌 Endpoints Principais

## **/alunos**
```
GET  /alunos
GET  /alunos/{id}
POST /alunos
PUT  /alunos/{id}
DELETE /alunos/{id}
```

## **/cursos**
```
GET  /cursos
POST /cursos
PUT  /cursos/{id}
DELETE /cursos/{id}
```

## **Relacionamento Aluno–Curso**
```
POST /alunos/{idAluno}/cursos/{idCurso}
```

---

# 🧪 Testes Unitários

Executar:

```
cd APP/backend
mvn test
```

Teste incluído:

✔ AlunoControllerTest.java

---

# ⚡ Testes de Carga (JMeter)

O arquivo do teste está em:

```
APP/backend/load-tests/academico_load_test.jmx
```

## Como rodar:

1. Abra o **JMeter**
2. File → Open
3. Selecione `academico_load_test.jmx`
4. Ajuste a URL caso necessário (padrão: `http://localhost:8080`)
5. Clique em ▶ **Start**
6. O relatório será exibido no painel “View Results Tree”

O teste simula:

- 20 usuários simultâneos
- GET em /alunos
- GET em /cursos
- POST em /auth/login
- 100 requisições totais

---

# 📡 Deploy

## Backend (Render)
Configurações:

```
Build: mvn clean package
Start: java -jar target/academico-0.0.1-SNAPSHOT.jar
```

## Frontend (Vercel)

```
Root Directory: frontend/
Build Command: npm run build
Output Directory: dist/
```

---

# 🆘 Troubleshooting

### ❌ Porta 8080 ocupada
```
netstat -ano | findstr :8080
taskkill /PID <id> /F
```

### ❌ Prometheus não conecta
No Linux, editar o arquivo:

```
docker/prometheus.yml
```

E usar:

```
targets: ['host.docker.internal:8080']
```

### ❌ Token inválido
Faça novo login em `/auth/login`.

---

# 📚 Referências

- Spring Boot Docs  
- Spring Security Docs  
- Spring Data JPA Docs  
- Springdoc OpenAPI  
- JMeter  
- Prometheus  
- Grafana  
- React + Vite  
- Render Docs  
- Vercel Docs  
