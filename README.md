# Garagem APTO

API REST para gerenciar as vagas de automóveis da garagem de um apartamento. Moradores criam a própria conta, completam o perfil e cadastram o seu carro em uma vaga livre. O administrador gerencia vagas e pessoas e pode intervir em qualquer carro. Qualquer usuário autenticado pode procurar um carro pela placa, por exemplo, para descobrir quem está ocupando a sua vaga.

## Tecnologias

- Java 21
- Spring Boot 4.2 (Web MVC, Data JPA, Validation, Security)
- Autenticação com JWT (`java-jwt`, algoritmo HS256) e senhas com BCrypt
- PostgreSQL
- Flyway (versionamento do banco)
- Springdoc OpenAPI (Swagger UI)
- Lombok
- Maven
- Docker Compose (banco e aplicação)

## Perfis de acesso

| Perfil | Como é criado | O que pode fazer |
|---|---|---|
| `MORADOR` | Cadastro em `POST /public/register` | Completar o próprio perfil, cadastrar e gerenciar o próprio carro, trocar a senha, consultar vagas e buscar carros por placa |
| `ADMIN` | Criado na inicialização, a partir das variáveis `ADMIN_USERNAME` e `ADMIN_PASSWORD` | Gerenciar vagas e pessoas, listar todos os carros, transferir o responsável de um carro e alterar ou excluir qualquer carro |

## Regras de negócio

- Todo cadastro público cria um usuário `MORADOR`. O morador precisa completar o perfil (nome, CPF, e-mail e apartamento) antes de cadastrar um carro.
- Cada carro tem um responsável e uma vaga.
- Uma pessoa só pode ser responsável por um carro.
- Uma vaga só pode ser ocupada por um carro.
- CPF, e-mail e apartamento são únicos por pessoa.
- A placa é única por carro.
- A combinação de número e bloco é única por vaga.
- O morador só consulta, altera e exclui os carros pelos quais é responsável (`403` nos demais).
- Uma vaga com carro vinculado não pode ser excluída.
- Uma pessoa com carro vinculado não pode ser excluída. Ao excluir uma pessoa, ela é desvinculada do usuário.
- O usuário `ADMIN` não possui perfil de pessoa (garantido por constraint no banco).

## Como executar

### Variáveis de ambiente

A aplicação não inicia sem elas.

| Variável | Descrição |
|---|---|
| `DB_URL` | URL JDBC do banco, por exemplo `jdbc:postgresql://localhost:5432/garagem_apto` |
| `DB_USERNAME` | Usuário do banco |
| `DB_PASSWORD` | Senha do banco |
| `JWT_SECRET` | Segredo que assina os tokens. Use um valor longo e aleatório, com pelo menos 32 bytes (por exemplo, `openssl rand -base64 48`) |
| `ADMIN_USERNAME` | Username do administrador criado na inicialização |
| `ADMIN_PASSWORD` | Senha do administrador criado na inicialização |

O administrador só é criado se ainda não existir um usuário com esse username. Alterar `ADMIN_PASSWORD` depois não muda a senha de um admin já criado.

### Opção 1: Maven (local)

Pré-requisitos: JDK 21 e PostgreSQL em execução.

```bash
git clone https://github.com/Fael3113/garagem-apto.git
cd garagem-apto
```

Crie o banco:

```sql
CREATE DATABASE garagem_apto;
```

Defina as variáveis e inicie:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/garagem_apto
export DB_USERNAME=seu_usuario
export DB_PASSWORD=sua_senha
export JWT_SECRET=um_segredo_longo_e_aleatorio
export ADMIN_USERNAME=admin
export ADMIN_PASSWORD=uma_senha_forte

sh mvnw spring-boot:run
```

No PowerShell:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/garagem_apto"
$env:DB_USERNAME="seu_usuario"
$env:DB_PASSWORD="sua_senha"
$env:JWT_SECRET="um_segredo_longo_e_aleatorio"
$env:ADMIN_USERNAME="admin"
$env:ADMIN_PASSWORD="uma_senha_forte"

.\mvnw.cmd spring-boot:run
```

As tabelas são criadas automaticamente pelo Flyway. A API fica disponível em `http://localhost:8080`.

### Opção 2: Docker Compose

O `docker-compose.yaml` sobe o PostgreSQL e a aplicação, usando a imagem `fael3113/garagem-apto`. O repositório ainda não contém um `Dockerfile` por estar em desenvolvimento.

Crie o arquivo `.env` na raiz do projeto (ambos estão no `.gitignore`):

`.env` e o `.env.docker`, usado pela aplicação (ou usar apenas um .env caso opte por editar essa parte localmente):

```env
DB_NAME=garagem_apto
DB_USERNAME=seu_usuario
DB_PASSWORD=sua_senha
DB_URL=jdbc:postgresql://db:5432/garagem_apto
JWT_SECRET=um_segredo_longo_e_aleatorio
ADMIN_USERNAME=admin
ADMIN_PASSWORD=uma_senha_forte
```

Depois:

```bash
docker compose up -d
```

## Documentação da API

- Swagger UI: http://localhost:8080/swagger/index.html
- OpenAPI (JSON): http://localhost:8080/api/api-docs

## Autenticação

1. Cadastre-se em `POST /public/register` (ou entre com o administrador).
2. Faça login em `POST /public/login` e copie o `token` da resposta.
3. Envie o token em todas as demais requisições:

```
Authorization: Bearer <token>
```

O token é válido por 24 horas. Rotas sem autenticação retornam erro de acesso negado.

## Endpoints

### Público

| Método | Rota | Descrição |
|---|---|---|
| POST | `/public/register` | Cria um usuário morador (`username`, `password`) |
| POST | `/public/login` | Autentica e retorna o token JWT |

### Conta

| Método | Rota | Acesso | Descrição |
|---|---|---|---|
| PUT | `/user/me/senha` | Morador | Altera a própria senha, exigindo a senha atual |

### Pessoa

| Método | Rota | Acesso | Descrição |
|---|---|---|---|
| POST | `/pessoa/me` | Morador | Completa o perfil (nome, CPF, e-mail e apartamento). Só pode ser feito uma vez |
| GET | `/pessoa/me` | Morador | Retorna o próprio perfil |
| PUT | `/pessoa/me` | Morador | Atualiza o e-mail do próprio perfil |
| GET | `/pessoa` | Admin | Lista as pessoas (sem CPF) |
| GET | `/pessoa/search?nome=` | Admin | Busca pessoas por parte do nome (sem CPF) |
| GET | `/pessoa/{id}` | Admin | Retorna os dados completos de uma pessoa |
| DELETE | `/pessoa/{id}` | Admin | Exclui a pessoa, se ela não tiver carro |

### Vaga

| Método | Rota | Acesso | Descrição |
|---|---|---|---|
| GET | `/vaga` | Autenticado | Lista as vagas |
| GET | `/vaga/{id}` | Autenticado | Busca uma vaga por ID |
| POST | `/vaga` | Admin | Cadastra uma vaga |
| DELETE | `/vaga/{id}` | Admin | Exclui a vaga, se ela não tiver carro |

### Carro

| Método | Rota | Acesso | Descrição |
|---|---|---|---|
| POST | `/carro` | Morador | Cadastra um carro, com o morador autenticado como responsável |
| GET | `/carro/me` | Morador | Lista os carros do morador autenticado |
| GET | `/carro` | Admin | Lista todos os carros |
| PUT | `/carro/{id}/responsavel` | Admin | Transfere o carro para outro responsável |
| GET | `/carro/{id}` | Admin ou dono | Busca um carro por ID |
| PUT | `/carro/{id}` | Admin ou dono | Altera modelo, placa e vaga |
| DELETE | `/carro/{id}` | Admin ou dono | Exclui o carro |
| GET | `/carro/placa?placa=` | Autenticado | Retorna modelo, placa e e-mail de contato do responsável |

### Códigos de erro

| Código | Quando acontece |
|---|---|
| `400` | Dados inválidos, ou usuário/senha incorretos |
| `403` | Sem permissão para a rota, ou carro de outro morador |
| `404` | Recurso não encontrado |
| `409` | Conflito com as regras de negócio (placa, CPF, e-mail ou vaga já em uso, perfil já cadastrado, vínculos existentes) |

## Exemplos de uso

**1. Cadastro e login do morador**

```bash
curl -X POST http://localhost:8080/public/register \
  -H "Content-Type: application/json" \
  -d '{"username": "maria", "password": "senhaSegura123"}'
```

```bash
curl -X POST http://localhost:8080/public/login \
  -H "Content-Type: application/json" \
  -d '{"username": "maria", "password": "senhaSegura123"}'
```

Resposta:

```json
{ "token": "eyJhbGciOiJIUzI1NiIs..." }
```

**2. O administrador cadastra uma vaga** (`POST /vaga`, com o token do admin)

```json
{
  "numero": "12",
  "bloco": "A"
}
```

**3. O morador completa o perfil** (`POST /pessoa/me`)

```json
{
  "nome": "Maria Silva",
  "cpf": "000.000.000-00",
  "email": "maria@exemplo.com",
  "apartamento": "101"
}
```

**4. O morador cadastra o carro** (`POST /carro`)

```json
{
  "modelo": "Fiat Argo",
  "placa": "ABC1D23",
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

**5. Qualquer usuário autenticado procura um carro pela placa**

```bash
curl "http://localhost:8080/carro/placa?placa=ABC1D23" \
  -H "Authorization: Bearer <token>"
```

## Segurança

- As senhas são armazenadas com hash BCrypt (com salt individual) e nunca são retornadas pela API.
- A API é stateless: a autenticação usa JWT assinado com `JWT_SECRET`, e o perfil (`cargo`) vai dentro do token.
- Todas as rotas exigem autenticação, exceto o registro, o login e a documentação.
- O CPF só aparece para o administrador, na consulta de uma pessoa por ID e no próprio perfil do morador.
- Segredos e credenciais vêm de variáveis de ambiente. Os arquivos `.env` e `.env.docker` não são versionados.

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
├── security     # Configuração do Spring Security, filtro e geração/validação do JWT
└── service      # Regras de negócio
```

As migrações do banco ficam em `src/main/resources/db/migration`:

| Migração | Conteúdo |
|---|---|
| `V1` | Tabela `pessoa` |
| `V2` | Tabela `carro` |
| `V3` | Tabela `vaga` |
| `V4` | Vaga no carro, com vínculo único |
| `V5` | Responsável único por carro |
| `V6` | Tabela `usuarios` (login e perfil de acesso) |

## Em desenvolvimento

- Front-End da aplicação.
