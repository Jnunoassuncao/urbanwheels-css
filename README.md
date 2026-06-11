# UrbanWheels — Projeto CSS

Projeto académico desenvolvido no âmbito da unidade curricular **Construção de Sistemas de Software (CSS)**.

O **UrbanWheels** simula uma plataforma de gestão de bicicletas partilhadas, com backend REST, interface web e aplicação desktop. O projeto foi desenvolvido em Java com foco em arquitetura por camadas, separação de responsabilidades, persistência de dados e integração entre diferentes clientes.

> Projeto preparado para portefólio académico. O desenvolvimento original foi realizado em grupo.

## Funcionalidades principais

- Gestão de estações de bicicletas.
- Gestão de bicicletas e respetivo estado.
- Criação e listagem de utilizadores.
- Registo de clientes e administradores.
- Levantamento e entrega de bicicletas.
- Registo de manutenções.
- API REST para comunicação entre backend e clientes.
- Interface web simples com Thymeleaf.
- Aplicação desktop em JavaFX que consome a API do backend.

## Tecnologias usadas

- **Java 17**
- **Spring Boot**
- **Spring Web / REST API**
- **Spring Data JPA**
- **PostgreSQL**
- **Thymeleaf**
- **JavaFX**
- **Maven**
- **Docker Compose** para base de dados local

## Estrutura do projeto

```txt
.
├── urbanwheels-backend/   # Backend Spring Boot + API REST + Thymeleaf
├── urbanwheels-desktop/   # Cliente desktop JavaFX
├── docs/                  # Documentação pública do projeto
├── pom.xml                # Projeto Maven multi-módulo
├── mvnw / mvnw.cmd        # Maven Wrapper
└── .env.example           # Exemplo de variáveis de ambiente
```

## Como executar localmente

### 1. Pré-requisitos

- Java 17+
- Docker Desktop
- Maven ou Maven Wrapper incluído no projeto

### 2. Criar a base de dados PostgreSQL

Na raiz do projeto:

```bash
docker compose -f urbanwheels-backend/docker-compose.yml up -d
```

Isto cria uma base de dados PostgreSQL local acessível em:

```txt
localhost:5433
Database: urbanwheels
User: postgres
Password: postgres
```

### 3. Executar o backend

No Windows:

```bash
mvnw.cmd -pl urbanwheels-backend spring-boot:run
```

Em Linux/macOS:

```bash
chmod +x mvnw
./mvnw -pl urbanwheels-backend spring-boot:run
```

Por omissão, o backend fica disponível em:

```txt
http://localhost:8081
```

Swagger/OpenAPI:

```txt
http://localhost:8081/swagger-ui.html
```

Interface web:

```txt
http://localhost:8081/web/estacoes
http://localhost:8081/web/bicicletas
```

### 4. Executar a aplicação desktop

Com o backend ligado, executa:

```bash
mvnw.cmd -pl urbanwheels-desktop javafx:run
```

Em Linux/macOS:

```bash
./mvnw -pl urbanwheels-desktop javafx:run
```

## Exemplos de endpoints

Criar uma estação:

```bash
curl -X POST "http://localhost:8081/api/estacoes?nome=CampoGrande&latitude=38.756&longitude=-9.155&capacidadeMaxima=20"
```

Listar estações:

```bash
curl http://localhost:8081/api/estacoes
```

Criar utilizador cliente:

```bash
curl -X POST "http://localhost:8081/api/utilizadores/cliente?email=cliente@example.com&nome=Cliente&tipoSubscricao=MENSAL"
```

Criar bicicleta:

```bash
curl -X POST "http://localhost:8081/api/bicicletas?modelo=CityBike&estacaoId=1"
```

Listar bicicletas:

```bash
curl http://localhost:8081/api/bicicletas
```

## Competências demonstradas

- Desenvolvimento backend com Spring Boot.
- Modelação de domínio com entidades JPA.
- Construção de API REST.
- Integração com base de dados PostgreSQL.
- Criação de cliente desktop com JavaFX.
- Organização Maven multi-módulo.
- Separação por camadas: controllers, services, repositories, DTOs e mappers.
- Documentação e preparação de projeto para GitHub.

## Autoria

Projeto académico de grupo desenvolvido por:

- João Nuno Assunção
- Adriano Neves
- Francisco Jorge

## Nota

Este repositório foi preparado para portefólio. O relatório académico original não foi incluído nesta versão pública para evitar expor números de aluno e dados institucionais desnecessários.
