# GetInfo Project

Este repositório contém a versão completa do projeto **GetInfo**, dividido em duas partes principais: o Frontend (React) e o Backend (Spring Boot). As pastas foram unificadas neste espaço para facilitar o gerenciamento do projeto como um todo.

## 🚀 Tecnologias Utilizadas

### Backend (`getinfo-backend`)
O backend do projeto foi desenvolvido em Java utilizando o ecossistema Spring Boot. As principais tecnologias são:
- **Java 21**
- **Spring Boot 3.4.4**
- **Spring Data JPA** (Persistência de dados)
- **MySQL** (Banco de dados relacional)
- **Lombok** (Redução de boilerplate code)
- **Maven** (Gerenciamento de dependências e build)

### Frontend (`getinfo-front`)
O frontend é uma Single Page Application construída com React, baseada em um template administrativo moderno.
- **React 19**
- **Vite** (Build tool e dev server ultra rápido)
- **CoreUI Free React Admin Template (v5)** (Biblioteca de UI)
- **Redux** (Gerenciamento de estado)
- **React Router DOM** (Navegação de rotas)
- **Sass** (Estilização avançada de CSS)
- **Chart.js** (Gráficos)

---

## ⚙️ Pré-requisitos
Antes de iniciar o projeto, certifique-se de ter as seguintes ferramentas instaladas em sua máquina:
- [Java Development Kit (JDK) 21+](https://www.oracle.com/java/technologies/downloads/)
- [Node.js](https://nodejs.org/) (incluindo `npm` ou `yarn`)
- [MySQL](https://www.mysql.com/)

---

## 🛠️ Como Executar o Projeto

O projeto é dividido em dois serviços que devem ser rodados simultaneamente. Siga as instruções abaixo:

### 1. Configurando e Executando o Backend

1. **Configuração do Banco de Dados (MySQL):**
   Abra seu cliente MySQL (ex: MySQL Workbench) ou a linha de comando e execute os seguintes comandos para preparar o banco para a aplicação:
   ```sql
   CREATE USER 'contratos_user'@'localhost' IDENTIFIED BY 'getinfo123';
   CREATE SCHEMA contratosdb;
   GRANT ALL PRIVILEGES ON contratosdb.* TO 'contratos_user'@'localhost';
   ```
   *(Nota: Caso a criação e inserção manual das tabelas seja necessária, verifique o arquivo `CREATE-TABLE.sql` disponível na pasta do backend).*

2. **Iniciando a API Spring Boot:**
   Você pode rodar diretamente pela sua IDE favorita (como IntelliJ IDEA, Eclipse ou VSCode), executando o arquivo principal:
   - Caminho: `getinfo-backend/contratos/src/main/java/com/getinfo/contratos/ContratosApplication.java`

   **Ou via terminal com Maven Wrapper:**
   Navegue até a pasta que contém o `pom.xml`:
   ```bash
   cd getinfo-backend/contratos
   ./mvnw spring-boot:run
   ```
   *(No Windows use `mvnw.cmd spring-boot:run`)*

   O backend estará acessível, geralmente, na porta **8080** (ex: `http://localhost:8080`).

### 2. Configurando e Executando o Frontend

1. **Instalando as dependências:**
   Abra um novo terminal e navegue até a pasta do frontend:
   ```bash
   cd getinfo-front
   ```
   Em seguida, instale os pacotes necessários utilizando NPM ou Yarn:
   ```bash
   npm install
   # ou
   yarn install
   ```

2. **Iniciando o Servidor de Desenvolvimento (Vite):**
   Ainda na pasta `getinfo-front`, rode:
   ```bash
   npm start
   # ou
   yarn start
   ```
   O terminal exibirá a URL local onde o frontend está rodando (por padrão com Vite, costuma ser `http://localhost:5173` ou `http://localhost:3000`). Acesse a URL no seu navegador.
