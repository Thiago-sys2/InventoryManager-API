# Guia de Instalação – Inventory Manager API
Este guia descreve como configurar e executar o projeto localmente.

## Sumario
- [Ferramentas Necessários](#1-ferramentas-necessárias)
    - [Java](#11-java)
    - [Maven](#12-maven)
    - [Git](#13-git)
    - [Docker & Docker Compose](#14-docker--docker-compose)
    - [DBeaver](#15-dbeaver)
    - [Postman](#16-postman)
- [Clonando o Repositório](#2-clonar-o-repositório)
- [Configure o Application.yml](#3-configure-o-applicationyml)
- [Subindo o Banco de Dados com Docker](#4-subindo-o-banco-de-dados-com-docker)
- [Subindo o Container](#5-subindo-o-container)
- [Acessando o Banco no Dbeaver](#6-acessando-o-banco-no-dbeaver)
- [Executando e Verificando se Funcionou](#7-executando-e-verificando-se-funcionou)
- [Problemas Comuns](#8-problemas-comuns)
- [Observações](#9-observações)

## 1. Ferramentas Necessárias

Instale **antes de tudo**:

### 1.1 Java
- Versão **17 ou superior**`
- Verificar instalação:`
```
java -version
```

### 1.2 Maven
- Versão 3.8+
- Verificar instalação:
```
mvn -version
```

### 1.3 Git
- Verificar instalação:
```
git --version
```

---

### 1.4 Docker & Docker Compose
- Utilizados para subir o banco de dados:
```
docker --version
docker compose version
```

---

### 1.5 DBeaver
- Ferramenta gráfica para visualizar o banco de dados:
[https://dbeaver.io/](https://dbeaver.io/)

---

### 1.6 Postman
- Ferramenta utilizada para testes de endpoints: [https://www.postman.com/](https://www.postman.com/downloads/)

---

## 2. Clonar o Repositório

```
git clone https://github.com/Thiago-sys2/InventoryManager-API
```

---

## 3. Configure o application.yml
- Verifique se está desse mesmo formato:

```
server:
  port: 8080

spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/inventorydb
    username: postgres
    password: postgres

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true
```

## 4. Subindo o Banco de Dados com Docker
- Verifique ou crie o arquivo ```docker-compose.yml``` na raiz do projeto:

``` 
version: '3.8'

services:

  postgres:
    image: postgres:16
    container_name: inventory_postgres
    restart: always
    environment:
      POSTGRES_DB: inventorydb
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data

volumes:
  postgres_data:
```

---

## 5. Subindo o Container
- No diretório do projeto:
  ``` docker compose up -d ```

- Verifique se o container está rodando:
  ``` docker ps ```

---

## 6. Acessando o Banco no DBeaver

1. Abra o DBeaver;
2. Clique em Nova Conexão;
3. Escolha o PostgreSQL;
4. Configure:

```
Host ----> localhost
Port ----> 5432
Database ----> inventorydb
Username ----> postgres
Password ----> postgres
```

---

## 7. Executando e verificando se funcionou
- Opção 1: ``` mvn spring-boot:run ```
- Opção 2: Execute a classe ``` BusListApplication.java```

## 8. Problemas Comuns

### 8.1 Porta já em uso
- Altere a porta no ```application.yml```

### 8.2 Token Inválido
- Verifique expiração do JWT
- Confirme o header Authorization

### 8.3 Falha na conexão com o banco
- Verifique se o Docker está rodando
- Confirme usuário e senha

---

## 9. Observações
- Toda alteração de estoque deve ser feita via movimentações
- Não manipular dados diretamente no banco em produção