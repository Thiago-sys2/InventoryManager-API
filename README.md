# InventoryManager API - README PRINCIPAL

## Sumario
- [Visão Geral](#1-inventorymanager---visão-geral)
- [Tecnologias Utilizads](#2-tecnologias-utilizadas)
- [Funcionalidades](#3-funcionalidades)
- [Segurança](#4-segurança)
- [Regras de negócio](#5-regras-de-negócio)
- [Estrutura do Projeto](#6-estrutura-do-projeto)
- [Execução rápida com Docker](#7-execução-rápida-com-docker)
- [Documentação da API](#8-documentação-da-api)
- [Documentação](#9-documentação)
- [Integração](#10-integração)

## 1. InventoryManager - Visão Geral

Sistema backend desenvolvido para controle de estoque e produção de portões em uma metalúrgica.

O projeto vai além de um simples controle de inventário, integrando gestão de materiais, movimentações e processo produtivo, garantindo rastreabilidade e consistência dos dados.

---

## 2. Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Security (JWT)
- Spring Data JPA
- PostgreSQL
- Docker / Docker Compose
- Dbeaver
- Postman
- Swagger
- Lombok
- Jakarta Validation

---

## 3. Funcionalidades

- Controle de usuários (ADMIN / USER)
- Autenticação com JWT
- Cadastro de materiais
- Controle de estoque
- Movimentações (entrada, saída, ajuste)
- Cadastro de produtos (portões)
- Estrutura de produção (BOM)
- Ordem de produção com consumo automático de materiais

--- 

## 4. Segurança

- Autenticação baseada em **JWT**
- Fíltro customizado (**JwtAuthenticationFilter**)
- Controle de acesso por:
    - **@PreAuthorize**
    - Roles(**ADMIN**, **USER**)
- Senhas criptografadas com **BCrypt**
- Spring Security 7+

Exemplo de autorização:
```
@PreAuthorize("hasRole('ADMIN')")
```

```
@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
```


## 5. Regras de Negócio
- Estoque nunca pode ser negativo
- Toda movimentação gera histórico
- Produção consome materiais automaticamente
- Apenas ADMIN pode alterar estruturas e usuários
- Ordem de produção não pode ser alterada após conclusão

## 6. Estrutura do projeto

```
src/main/java/
├── config
├── controller
├── dtos
├── exceptions
├── model
├── repository
├── security
├── service
```

## 7. Execução Rápida com Docker

```
docker-compose up -d
```

A API estará disponível em:
```
http://localhost:8080
```

## 8. Documentação da API
Swagger:
```
http://localhost:8080/swagger-ui.html
```

## 9. Documentação

Abaixo estão os documentos disponíveis:

| Documento                                     | Descrição                                                       |
|-----------------------------------------------|-----------------------------------------------------------------|
| [Guia de Instalação](./docs/installation.md)  | Instruções para configurar o ambiente local e executar o projeto |

---

## 10. Integração
- API REST pronta para integração com frontend (Angular futuramente)
- CORS configurado para ambiente local