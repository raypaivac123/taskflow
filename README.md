# TaskFlow

Sistema web para gerenciamento de tarefas, desenvolvido com **Spring Boot** no back-end e **HTML, CSS e JavaScript** no front-end.

O projeto foi estruturado com foco educacional, demonstrando na prática como funciona a integração entre **front-end e API REST**, utilizando uma arquitetura organizada e próxima das práticas do mercado.

---

## Objetivo

Este projeto foi desenvolvido com finalidade **educacional e profissional**, com o objetivo de demonstrar:

- como criar uma API REST com Spring Boot
- como organizar um projeto utilizando arquitetura MVC
- como conectar front-end e back-end
- como documentar uma API utilizando Swagger (OpenAPI)
- como estruturar um projeto de forma profissional
- como aplicar boas práticas de desenvolvimento

O sistema também pode ser utilizado como base para ensino de desenvolvimento web para iniciantes.

---

## Tecnologias utilizadas

### Back-end
- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Lombok
- Gradle
- MySQL

### Front-end
- HTML
- CSS
- JavaScript

### Documentação da API
- Swagger (OpenAPI)

---

## Funcionalidades

- Cadastro de tarefas
- Listagem de tarefas
- Atualização de tarefas
- Exclusão de tarefas
- Login de usuário
- Integração com banco de dados
- Documentação da API
- Organização de código em camadas
- Separação entre front-end e back-end

---

## Arquitetura do projeto

O projeto segue o padrão MVC (Model-View-Controller), amplamente utilizado no mercado:

Model  
Representa as entidades do sistema e estrutura dos dados.

Repository  
Responsável pela comunicação com o banco de dados.

Service  
Contém as regras de negócio da aplicação.

Controller  
Responsável por receber as requisições da API e retornar as respostas.

---

## Estrutura de pastas

src  
 ├── main  
 │   ├── java  
 │   │   └── br.com.taskflow  
 │   │        ├── controller  
 │   │        ├── service  
 │   │        ├── repository  
 │   │        └── model  
 │  
 │   └── resources  
 │        ├── static  
 │        │    ├── css  
 │        │    ├── js  
 │        │    └── img  
 │        │
 │        ├── templates  
 │        └── application.properties  

---

## Como executar o projeto

1. Clonar o repositório

git clone https://github.com/raypaivac123/taskflow

2. Abrir o projeto no IntelliJ IDEA

3. Configurar o banco de dados no arquivo:

src/main/resources/application.properties

4. Executar a classe principal:

DemoApplication

---

## Acessar a aplicação

Após iniciar o projeto:

API:

http://localhost:8080

Documentação Swagger:

http://localhost:8080/swagger-ui/index.html

---

## Endpoints da API

Tarefas

GET  
/tarefas  

POST  
/tarefas  

PUT  
/tarefas/{id}  

DELETE  
/tarefas/{id}  

Login

POST  
/login  

---

## Diferenciais do projeto

- Estrutura organizada seguindo boas práticas
- Separação clara entre responsabilidades
- Código preparado para fins didáticos
- Documentação automática da API com Swagger
- Uso de Lombok para redução de código repetitivo
- Integração entre front-end e back-end
- Base pronta para evolução do sistema

---

## Possíveis evoluções

- autenticação com Spring Security
- cadastro de usuários
- controle de permissões
- integração com banco em nuvem
- deploy da aplicação
- criação de interface mais avançada
- integração com API externa

---

## Autora

Rayssa Paiva Carvalho  

Instrutora de Tecnologia - SENAC DF  
Graduada em Ciência da Computação  

Foco em desenvolvimento back-end com Java e Spring Boot.
