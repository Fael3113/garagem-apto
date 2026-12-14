# Garagem APTO
 
API REST para gerenciar as vagas de automóveis da garagem de um apartamento. Permite cadastrar moradores, vagas e carros, controlando qual carro ocupa cada vaga e quem é o responsável por ele.
 
## Tecnologias
 
- Java 21
- Spring Boot (Web MVC, Data JPA, Validation)
- PostgreSQL
- Flyway (versionamento do banco)
- Springdoc OpenAPI (Swagger UI)
- Lombok
- Maven
 
## Regras de negócio
 
- Cada carro tem um responsável e uma vaga.
- Uma pessoa só pode ser responsável por um carro.
- Uma vaga só pode ser ocupada por um carro.
- CPF, e-mail e apartamento são únicos por pessoa.
- A placa é única por carro.
- A combinação de número e bloco é única por vaga.
 
## Como executar
 
### Pré-requisitos
 
- JDK 21
- PostgreSQL em execução
 
### 1. Clone o repositório
 
```bash
git clone https://github.com/Fael3113/garagem-apto.git
cd garagem-apto
```
 
### 2. Crie o banco de dados
 
```sql
CREATE DATABASE garagem_apto;
```
 
### 3. Defina as variáveis de ambiente
 
```bash
export DB_URL=jdbc:postgresql://localhost:5432/garagem_apto
export DB_USERNAME=seu_usuario
export DB_PASSWORD=sua_senha
```
 
No PowerShell:
 
```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/garagem_apto"
$env:DB_USERNAME="seu_usuario"
$env:DB_PASSWORD="sua_senha"
```
 
### 4. Inicie a aplicação
 
```bash
sh mvnw spring-boot:run
```
 
No Windows, use `mvnw.cmd spring-boot:run`.
 
As tabelas são criadas automaticamente pelo Flyway. A API fica disponível em `http://localhost:8080`.
 
## Documentação da API
 
- Swagger UI: http://localhost:8080/swagger/index.html
- OpenAPI (JSON): http://localhost:8080/api/api-docs
 
## Endpoints
 
| Recurso | Método | Rota | Descrição |
|---|---|---|---|
| Pessoa | GET | `/pessoa` | Lista todas as pessoas |
| Pessoa | GET | `/pessoa/{id}` | Busca uma pessoa por ID |
| Pessoa | GET | `/pessoa/search?nome=` | Busca pessoas por parte do nome |
| Pessoa | POST | `/pessoa` | Cadastra uma pessoa |
| Pessoa | PUT | `/pessoa/{id}` | Atualiza uma pessoa |
| Pessoa | DELETE | `/pessoa/{id}` | Exclui uma pessoa |
| Vaga | GET | `/vaga` | Lista todas as vagas |
| Vaga | GET | `/vaga/{id}` | Busca uma vaga por ID |
| Vaga | POST | `/vaga` | Cadastra uma vaga |
| Vaga | PUT | `/vaga/{id}` | Atualiza uma vaga |
| Vaga | DELETE | `/vaga/{id}` | Exclui uma vaga |
| Carro | GET | `/carro` | Lista todos os carros |
| Carro | GET | `/carro/{id}` | Busca um carro por ID |
| Carro | POST | `/carro` | Cadastra um carro |
| Carro | PUT | `/carro/{id}` | Atualiza um carro |
| Carro | DELETE | `/carro/{id}` | Exclui um carro |
 
## Exemplos de uso
 
Cadastre primeiro a pessoa e a vaga, depois o carro.
 
**`POST /pessoa`**
 
```json
{
  "nome": "Maria Silva",
  "cpf": "000.000.000-00",
  "email": "maria@exemplo.com",
  "apartamento": "101"
}
```
 
**`POST /vaga`**
 
```json
{
  "numero": "12",
  "bloco": "A"
}
```
 
**`POST /carro`**
 
```json
{
  "modelo": "Fiat Argo",
  "placa": "ABC1D23",
  "responsavelId": 1,
  "vagaId": 1
}
```
 
Resposta (`201 Created`):
 
```json
{
  "id": 1,
  "modelo": "Fiat Argo",
  "placa": "ABC1D23",
  "responsavel": "Maria Silva",
  "vaga": "12"
}
```
 
## Estrutura do projeto
 
```
src/main/java/dev/Rafael/GaragemAPTO
├── config       # OpenAPI e tratamento global de exceções
├── controller   # Endpoints, requests e responses
├── docs         # Interfaces com as anotações do Swagger
├── entity       # Entidades JPA
├── exceptions   # Exceções de domínio
├── mapper       # Conversão entre entidades e DTOs
├── repository   # Acesso a dados
└── service      # Regras de negócio
```
 
As migrações do banco ficam em `src/main/resources/db/migration`.
 
