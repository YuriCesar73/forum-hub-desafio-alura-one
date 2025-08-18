# 📝 Fórum API

Este projeto é a solução do desafio do bootcamp da Alura ONE. 

É uma API de fórum construída com **Spring Boot**, **Spring Security**, **JPA/Hibernate** e **PostgreSQL**, com controle de tópicos e usuários.

---

## ⚡ Funcionalidades

- Cadastro e autenticação de usuários  
- Criação, listagem, atualização e exclusão de tópicos  
- Validação de tópicos duplicados (título + mensagem)  
- Segurança com JWT  
- Banco versionado com **Flyway**  

---

## 🛠️ Tecnologias utilizadas

- Java 21+  
- Spring Boot 3  
- Spring Security  
- JWT  
- Hibernate / JPA  
- PostgreSQL  
- Flyway  
- Maven  
- Lombok  

---

## 🚀 Como rodar o projeto

1. Clone o repositório:

```bash
git clone https://github.com/YuriCesar73/forum-hub-desafio-alura-one.git
cd forum-hub-desafio-alura-one
```
2. Configure o banco de dados no application.properties:
spring.datasource.url=jdbc:postgresql://localhost:5432/seubanco
spring.datasource.username=usuario
spring.datasource.password=senha
spring.jpa.hibernate.ddl-auto=none
spring.flyway.enabled=true

3. Execute o projeto na sua IDE (Eclipse, VS Code, etc)

## Documentação da API
**OBS**: Todas as rotas, com exceção de login e cadastrar usuário, precisam do token gerado ao fazer o login. 


#### Retorna todos os itens

```http
  GET /topicos
```


#### Retorna um tópico específico
```http
  GET /topicos/{id}
```


#### Cria um tópico

```http
  POST /topicos
```



#### Atualiza um tópico

```http
  PUT /topicos
```

#### Remove um tópico

```http
  DELETE /topicos/{ID}
```


#### Cria um usuário

```http
  POST /usuarios
```

#### Realiza login

```http
  POST /login
```

## Futuras melhorias/funcionalidades

- Extensão dos models da aplicação (respostas, perfis, cursos, etc)
- Documentação da API com Swagger
- Testes
