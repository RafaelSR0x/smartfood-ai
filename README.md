# SmartFood AI

API REST para uma plataforma de delivery, desenvolvida com Java e Spring Boot. O projeto tem como objetivo praticar e demonstrar conceitos de desenvolvimento backend, autenticação, persistência de dados, validação e organização por domínios.

## Tecnologias

- **Java 21**
- **Spring Boot 4**
- **Spring Web** — criação dos endpoints REST
- **Spring Security** — autenticação e proteção dos endpoints
- **JWT** — geração e validação de tokens
- **Spring Data JPA / Hibernate** — persistência e mapeamento objeto-relacional
- **PostgreSQL** — banco de dados relacional
- **Bean Validation** — validação dos dados de entrada
- **Springdoc OpenAPI / Swagger UI** — documentação e testes manuais da API
- **Maven** — gerenciamento de dependências e build
- **Docker** — containerização da aplicação

## Funcionalidades implementadas

### Autenticação e usuários

- Cadastro de clientes com perfil `CUSTOMER`.
- Cadastro de proprietários de restaurantes com perfil `RESTAURANT_OWNER`.
- Login com email e senha.
- Senhas armazenadas com hash BCrypt.
- Autenticação baseada em JWT.
- Validação de email duplicado.
- Definição do perfil pelo backend durante o cadastro.

### Restaurantes e endereços

- Criação de restaurante vinculada ao usuário proprietário.
- Criação do endereço associado ao restaurante.
- Validação dos dados recebidos.
- Retorno dos dados do restaurante por meio de DTOs.

## Arquitetura e organização

O projeto segue uma organização modular por domínio/funcionalidade, separando responsabilidades e facilitando a evolução da aplicação.

Estrutura ilustrativa dos pacotes:

```text
src/
└── main/
    ├── java/
    │   └── com/smartfood/
    │       ├── infra/
    │       │   ├── exception/
    │       │   └── security/
    │       ├── user/
    │       │   ├── controller/
    │       │   ├── dto/
    │       │   ├── entity/
    │       │   ├── repository/
    │       │   └── service/
    │       └── restaurant/
    │           ├── controller/
    │           ├── dto/
    │           ├── entity/
    │           ├── mapper/
    │           ├── repository/
    │           └── service/
    └── resources/
        └── application.properties
```

> A estrutura acima é uma representação dos principais módulos. Os pacotes podem evoluir conforme novas funcionalidades forem implementadas.

### Fluxo de cadastro de proprietário

1. A API recebe os dados do usuário e do restaurante.
2. Valida os dados de entrada.
3. Verifica se o email já está cadastrado.
4. Cria o usuário com o perfil `RESTAURANT_OWNER`.
5. Cria o restaurante vinculado ao usuário.
6. Persiste o endereço associado ao restaurante.

O cadastro é executado em uma transação para manter a consistência entre a criação do usuário e do restaurante.

## Pré-requisitos

Para executar o projeto localmente, tenha instalado:

- Java 21
- Maven (ou utilize o Maven Wrapper, caso esteja disponível no projeto)
- PostgreSQL
- Docker, caso queira executar a aplicação em container

## Variáveis de ambiente

As configurações sensíveis e os dados de conexão com o banco são fornecidos por variáveis de ambiente. Neste projeto, elas são organizadas em um arquivo `.env` na raiz.

Exemplo de conteúdo do `.env`:

```env
DB_URL=jdbc:postgresql://localhost:5432/smartfood_ai
DB_USERNAME=seu_usuario
DB_PASSWORD=sua_senha
```

Ajuste os valores conforme a configuração do PostgreSQL na sua máquina.

**Cuidados importantes:**

- Não versione o arquivo `.env`. Mantenha-o no `.gitignore`.
- Disponibilize um `.env.example` com nomes das variáveis e valores fictícios, sem credenciais reais.
- O Spring Boot não carrega automaticamente um arquivo `.env` em todas as formas de execução. Garanta que as variáveis sejam exportadas no ambiente antes de iniciar a aplicação, ou configure sua IDE/Docker Compose para carregá-las.
- Não compartilhe senhas ou tokens em commits, prints ou documentação.

### Exemplo de `.env.example`

```env
DB_URL=jdbc:postgresql://localhost:5432/smartfood_ai
DB_USERNAME=seu_usuario
DB_PASSWORD=altere_esta_senha
```

## Executando localmente

1. Crie o banco de dados PostgreSQL:

```sql
CREATE DATABASE smartfood_ai;
```

2. Crie o arquivo `.env` na raiz e configure as variáveis indicadas na seção anterior.

3. Garanta que `DB_URL`, `DB_USERNAME` e `DB_PASSWORD` estejam disponíveis no ambiente em que a aplicação será iniciada. Se estiver usando uma IDE, configure essas variáveis na configuração de execução ou utilize um recurso de carregamento de `.env`.

4. Execute a aplicação pelo Maven:

```bash
./mvnw spring-boot:run
```

Se o projeto não tiver Maven Wrapper, utilize:

```bash
mvn spring-boot:run
```

A API ficará disponível em:

```text
http://localhost:8080
```

## Executando com Docker

O projeto possui um `Dockerfile` para construir a imagem da aplicação.

### 1. Construir a imagem

Na raiz do projeto, execute:

```bash
docker build -t smartfood-ai .
```

### 2. Executar o container

Se o PostgreSQL estiver instalado e rodando diretamente na máquina host Linux, execute:

```bash
docker run -d \
  --name smartfood-ai \
  -p 8080:8080 \
  --add-host=host.docker.internal:host-gateway \
  --env-file .env \
  --restart unless-stopped \
  smartfood-ai
```

Nesse cenário, configure o `DB_URL` no `.env` para que o container alcance o PostgreSQL do host:

```env
DB_URL=jdbc:postgresql://host.docker.internal:5432/smartfood_ai
DB_USERNAME=seu_usuario
DB_PASSWORD=sua_senha
```

Se o banco estiver em outro container ou em um serviço remoto, ajuste o `DB_URL` para o endereço correspondente. A opção `--add-host` é especialmente útil no Docker Engine para Linux quando o banco está no host.

### 3. Consultar os logs

```bash
docker logs -f smartfood-ai
```

### 4. Parar e iniciar o container

```bash
docker stop smartfood-ai
docker start smartfood-ai
```

### 5. Remover o container

```bash
docker rm -f smartfood-ai
```

> O comando acima considera que o PostgreSQL já está disponível e acessível pela aplicação. A execução da API em container não cria automaticamente um banco de dados.

## Documentação da API

A documentação interativa é disponibilizada pelo Swagger UI após iniciar a aplicação:

- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **OpenAPI JSON:** http://localhost:8080/v3/api-docs

Pelo Swagger UI é possível visualizar os endpoints, consultar os modelos de requisição e resposta e realizar testes manuais.

## Endpoints disponíveis

Os endpoints abaixo representam as rotas de autenticação implementadas.

| Método | Endpoint | Descrição | Acesso |
|---|---|---|---|
| `POST` | `/auth/register` | Cadastro de cliente (`CUSTOMER`) | Público |
| `POST` | `/auth/register/restaurant-owner` | Cadastro de proprietário e restaurante (`RESTAURANT_OWNER`) | Público |
| `POST` | `/auth/login` | Autenticação e obtenção do JWT | Público |

### Autenticação nas rotas protegidas

Para acessar endpoints protegidos, envie o token JWT no cabeçalho HTTP:

```http
Authorization: Bearer SEU_TOKEN
```

Os endpoints de cadastro e login são públicos. Os demais endpoints protegidos exigem autenticação conforme a configuração do Spring Security.

## Tratamento de erros e validação

A aplicação utiliza Bean Validation para validar os dados recebidos nos DTOs e um tratamento centralizado de exceções para padronizar respostas de erro.

Entre os cenários tratados estão:

- Dados de entrada inválidos.
- Email já cadastrado.
- Credenciais de login inválidas.

## Testes

Até o momento, os fluxos implementados foram verificados manualmente pelo Swagger UI, incluindo:

- Cadastro de cliente.
- Cadastro de proprietário de restaurante.
- Criação automática do restaurante e endereço no cadastro do proprietário.
- Login de usuários cadastrados.
- Validação de email duplicado.

Esses procedimentos são testes manuais; não representam uma suíte de testes automatizados.

## Próximos passos

O projeto pode evoluir com funcionalidades como:

- Consulta e atualização de restaurantes.
- Gerenciamento de pratos e cardápios.
- Criação e acompanhamento de pedidos.
- Regras de autorização por perfil.
- Integração com recursos de IA.
- Testes automatizados.

## Licença

Este projeto está licenciado sob a [MIT License](LICENSE).

Consulte o arquivo [LICENSE](LICENSE) para mais informações.