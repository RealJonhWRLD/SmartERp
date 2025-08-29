# smartERP — ERP modular com Spring Boot

[![Java](https://img.shields.io/badge/Java-21-007396?logo=java)](https://adoptium.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.x-6DB33F?logo=springboot)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-14+-4169E1?logo=postgresql)](https://www.postgresql.org/)
[![Maven](https://img.shields.io/badge/Maven-3.9+-C71A36?logo=apachemaven)](https://maven.apache.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](#-licença)

---

## 📌 Visão Geral

O **smartERP** é um projeto modular de **ERP (Enterprise Resource Planning)** desenvolvido em **Java 21 + Spring Boot 3.5.x**, com **PostgreSQL** para persistência.  
Ele já traz a base de um sistema profissional: **autenticação JWT**, **autorização por perfis**, **estrutura em camadas limpas** e preparado para crescer com novos módulos (financeiro, vendas, estoque, relatórios).

Este projeto faz parte do meu **portfólio**, com foco em **boas práticas, organização e escalabilidade**.

---

## 🚀 Tecnologias Utilizadas

- **Linguagem:** Java 21  
- **Framework:** Spring Boot 3.5.x  
- **Módulos Spring:**  
  - Web (REST API)  
  - Security (JWT + Roles)  
  - Data JPA (Hibernate)  
  - Validation (Bean Validation)  
- **Banco de Dados:** PostgreSQL  
- **Segurança:** JSON Web Token (JJWT 0.11.5, algoritmo HS256)  
- **Dev Tools:** Maven, Lombok, Spring DevTools  
- **Qualidade:** Spring Boot Test, Spring Security Test  
- **Observabilidade:** Spring Boot Actuator (health check)  
- **Documentação API:** Springdoc OpenAPI (Swagger UI)

---

## 🏗️ Arquitetura

O projeto segue uma arquitetura limpa e em camadas:

src/main/java/com/smarterp
├── controller/ # Endpoints REST
├── dto/ # Objetos de transferência (request/response)
├── exception/ # Exceções customizadas e handler global
├── model/ # Entidades JPA (mapeamento banco)
├── repository/ # Repositórios Spring Data JPA
├── security/ # Configuração de segurança e JWT
├── service/ # Regras de negócio
└── SmartErpApplication.java # Classe principal

markdown
Copiar
Editar

- **Controllers** → expõem a API  
- **DTOs** → isolam a entrada e saída de dados  
- **Service** → concentra a regra de negócio  
- **Repository** → comunicação com banco via Spring Data  
- **Security** → `JwtFilter`, `JwtUtil`, `SecurityConfig`  
- **Exception** → handler global padronizando respostas

---

## 🔐 Autenticação & Segurança

- **Login/Register** com email e senha  
- **Token JWT** assinado com segredo Base64 ≥ 256 bits  
- **Roles** (`ROLE_USER`, `ROLE_ADMIN`) controlando acesso  
- **Endpoints protegidos** com `@PreAuthorize`  

Exemplo de fluxo:
1. `POST /auth/register` → cria usuário + retorna token  
2. `POST /auth/login` → autentica + retorna token  
3. Usar token no header:  
Authorization: Bearer <seu_token>

markdown
Copiar
Editar

---

## 📚 Endpoints principais

| Método | Rota             | Descrição                  | Auth        |
|--------|------------------|----------------------------|-------------|
| POST   | `/auth/register` | Cria usuário + token       | ❌          |
| POST   | `/auth/login`    | Login e gera token         | ❌          |
| GET    | `/usuarios`      | Lista usuários             | ✅ ADMIN    |
| GET    | `/actuator/health` | Healthcheck (se actuator) | ❌          |

---

## ⚙️ Como Rodar Localmente

### Pré-requisitos
- Java 21  
- Maven 3.9+  
- PostgreSQL rodando  

### Variáveis de ambiente necessárias
- `DB_URL` → `jdbc:postgresql://localhost:5432/smarterp`  
- `DB_USER` / `DB_PASS`  
- `JWT_SECRET` (Base64 ≥ 32 bytes)  
- `JWT_EXPIRATION` (opcional, default `86400000`)  
- `CORS_ALLOWED_ORIGINS` (ex: `http://localhost:5173,http://localhost:3000`)

### Passos
```bash
# clonar o repositório
git clone https://github.com/RealJonhWRLD/smarterp.git
cd smarterp

# rodar em dev
export DB_URL=jdbc:postgresql://localhost:5432/smarterp
export DB_USER=postgres
export DB_PASS=postgres
export JWT_SECRET=$(openssl rand -base64 32)

mvn spring-boot:run
Swagger (se incluído no pom):
👉 http://localhost:8080/swagger-ui.html

🧪 Testes
Rodar todos os testes:

bash
Copiar
Editar
mvn test
🗺️ Roadmap (próximas features)
 Módulo de Financeiro (contas a pagar/receber, fluxo de caixa)

 Módulo de Vendas/Estoque

 Paginação e filtros em listagens

 Migração de banco com Flyway

 Deploy em nuvem (Docker + CI/CD)

 Dashboard com indicadores

📸 Prints (opcional)
(adicione aqui imagens do Swagger, do Postman ou do front integrado quando pronto)

📄 Licença
Este projeto está licenciado sob a MIT License.

👤 Autor
João Pedro (RealJonhWRLD)
💼 Desenvolvedor Fullstack • Java | Spring Boot | React | PostgreSQL

GitHub: @RealJonhWRLD
LinkedIn: https://www.linkedin.com/in/jp-damasceno/
