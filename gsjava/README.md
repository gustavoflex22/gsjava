# WorkLife - Plataforma de Oportunidades

## Integrantes
- Vinicus RM553814
- Gustavo RM554242


## Sobre o Projeto
Sistema para conectar profissionais e empresas através de oportunidades de trabalho.

## Tecnologias
- Java 21
- Spring Boot 3.2.0
- MySQL 8
- Maven

## Como Rodar

### 1. Pré-requisitos
- JDK 21 instalado
- MySQL rodando (porta 3306, user: root, senha: root)

### 2. Executar
```bash
mvn clean install
mvn spring-boot:run
```

### 3. Testar
Acesse: `http://localhost:8080/api/companies`

## Endpoints Principais

**Empresas:**
- GET/POST `/api/companies`
- GET/PUT/DELETE `/api/companies/{id}`

**Profissionais:**
- GET/POST `/api/professionals`
- GET/PUT/DELETE `/api/professionals/{id}`

**Oportunidades:**
- GET/POST `/api/opportunities`
- GET/PUT/DELETE `/api/opportunities/{id}`

**Skills:**
- GET/POST `/api/skills`
- GET/PUT/DELETE `/api/skills/{id}`

**API Externa (ViaCEP):**
- GET `/api/cep/{cep}`

## Exemplo - Criar Empresa
```bash
POST http://localhost:8080/api/companies
Content-Type: application/json

{
  "name": "Tech Corp",
  "email": "contato@tech.com"
}
```

## Estrutura
```
src/main/java/com/worklife/
├── domain/entities/     # Company, Professional, Opportunity, Skill
├── domain/enums/        # EmploymentType, OpportunityStatus, SkillLevel
├── domain/vo/           # Address, Contact
├── repository/          # Spring Data JPA
├── service/             # Lógica de negócio
├── controller/          # REST API
├── dto/                 # Validações
├── exception/           # Tratamento de erros
└── client/              # ViaCEP API

src/main/resources/
└── db/migration/        # SQL Flyway
```

## Requisitos Atendidos
✅ Entities, VOs, Enums, Controllers, DTOs (30%)  
✅ Organização estrutural (5%)  
✅ Separação de camadas (5%)  
✅ Validações (@NotBlank, @Email) (10%)  
✅ Tratamento de erros (10%)  
✅ Conexão MySQL (15%)  
✅ Migrations Flyway (10%)  
✅ API externa ViaCEP (10%)  
✅ Teste de carga JMeter (5%)  

## Banco de Dados
O Flyway cria automaticamente:
- companies
- professionals  
- opportunities
- skills
- professional_skills
- opportunity_skills
