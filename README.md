# 🔧 Sistema de Oficina Mecânica

Sistema desenvolvido em Java para gerenciamento de uma oficina mecânica, permitindo o cadastro de clientes, veículos, serviços e ordens de serviço, com persistência de dados em um banco relacional MySQL.

O projeto foi desenvolvido como parte da Situação de Aprendizagem da Unidade Curricular de Programação de Aplicativos do curso Técnico em Desenvolvimento de Sistemas — SENAI.

## 📌 Objetivo

Desenvolver uma aplicação funcional que facilite o gerenciamento dos serviços de uma oficina mecânica, garantindo a integridade dos dados e a aplicação das regras de negócio definidas nos requisitos mínimos do projeto.

## 🚀 Tecnologias utilizadas

- Java 17
- MySQL
- JDBC (Java Database Connectivity)
- Maven
- Arquitetura MVC (Model, View e Controller)
- DAO (Data Access Object)

## ⚙️ Funcionalidades

### Clientes

- Cadastrar, listar, buscar, atualizar e excluir clientes.
- Validar números de telefone.

### Veículos

- Cadastrar, listar, buscar, atualizar e excluir veículos.
- Vincular veículos a clientes cadastrados.
- Pesquisar veículos por ID ou placa.
- Impedir o cadastro de placas duplicadas.

### Serviços

- Cadastrar, listar, buscar, atualizar e excluir serviços.
- Definir o preço da mão de obra.
- Validar descrições e preços.

### Ordens de Serviço (OS)

- Cadastrar, listar, buscar, atualizar e excluir ordens de serviço.
- Vincular uma OS a um veículo e a um serviço.
- Calcular automaticamente o valor inicial da OS.
- Registrar automaticamente a data de abertura.
- Alterar o status e finalizar ordens de serviço.
- Emitir um espelho da OS pelo console.

## 📋 Regras de negócio

| Código | Regra |
| --- | --- |
| RN01 | Todo veículo deve estar vinculado a um cliente cadastrado. |
| RN02 | O valor total da OS deve ser, no mínimo, igual ao preço da mão de obra do serviço. |
| RN03 | Toda nova OS deve iniciar com o status **Em Análise**. |
| RN04 | Não é permitido cadastrar placas de veículos duplicadas. |
| RN05 | Uma OS não pode ser concluída sem um serviço associado. |

### Status disponíveis

- Em Análise
- Em Execução
- Concluída

## 🗄️ Banco de dados

O sistema utiliza o banco de dados `oficina_db`, composto pelas quatro entidades da modelagem mínima:

| Tabela | Campos |
| --- | --- |
| `cliente` | `id_cliente`, `nome`, `telefone` |
| `veiculo` | `id_veiculo`, `id_cliente`, `placa`, `modelo`, `ano` |
| `servico` | `id_servico`, `descricao`, `preco_mao_obra` |
| `ordem_servico` | `id_os`, `id_veiculo`, `id_servico`, `data_abertura`, `valor_total`, `status` |

### Relacionamentos

```mermaid
erDiagram
    CLIENTE ||--o{ VEICULO : possui
    VEICULO ||--o{ ORDEM_SERVICO : recebe
    SERVICO ||--o{ ORDEM_SERVICO : compoe
```

A modelagem mínima utiliza um serviço por ordem de serviço.

## 📂 Estrutura do projeto

```text
src/main/java/com/mecanica/
├── Main.java
├── model/
│   ├── Cliente.java
│   ├── ClienteDAO.java
│   ├── Veiculo.java
│   ├── VeiculoDAO.java
│   ├── Servico.java
│   ├── ServicoDAO.java
│   ├── OrdemServico.java
│   └── OrdemServicoDAO.java
├── controller/
│   ├── ClienteController.java
│   ├── VeiculoController.java
│   ├── ServicoController.java
│   └── OrdemServicoController.java
├── view/
│   ├── ClienteView.java
│   ├── VeiculoView.java
│   ├── ServicoView.java
│   └── OrdemServicoView.java
└── util/
    └── ConnectionFactory.java
```

### Arquitetura

- **Model:** representa as entidades do sistema.
- **DAO:** realiza as operações de persistência e consulta no MySQL.
- **Controller:** concentra as validações e regras de negócio.
- **View:** realiza a interação com o usuário pelo console.
- **Main:** integra os módulos e controla o menu principal.
- **ConnectionFactory:** gerencia a criação das conexões JDBC.

## 💻 Como executar

### Pré-requisitos

- JDK 17 ou superior.
- MySQL instalado e em execução.
- Maven instalado.
- Uma IDE Java, como IntelliJ IDEA, Eclipse ou VS Code (opcional).

### Configuração

1. Clone ou baixe o repositório.
2. Execute o script SQL do projeto no MySQL para criar o banco `oficina_db` e suas tabelas.
3. Configure a conexão no arquivo `ConnectionFactory.java` de acordo com o seu ambiente:

   ```java
   String url = "jdbc:mysql://localhost:3306/oficina_db";
   ```

   Configure também o usuário e a senha do MySQL. Evite publicar credenciais reais no repositório.

4. Na raiz do projeto, instale as dependências e compile:

   ```bash
   mvn clean compile
   ```

5. Execute a classe `com.mecanica.Main` pela sua IDE.

> Caso o banco já possua dados, evite executar comandos `DROP TABLE`, pois eles excluem os registros existentes.

## 🖥️ Menu principal

```text
==========================================
         SISTEMA DE OFICINA MECÂNICA
==========================================
                 MENU PRINCIPAL
------------------------------------------
  1. Gerenciar Clientes
  2. Gerenciar Veículos
  3. Gerenciar Serviços
  4. Gerenciar Ordens de Serviço
------------------------------------------
  0. Encerrar Sistema
==========================================
Escolha uma opção:
```

## 👨‍💻 Autor

**Pedro Machado**

- Curso: Técnico em Desenvolvimento de Sistemas
- Instituição: SENAI
- Unidade Curricular: Programação de Aplicativos
- Ano: 2026

---

Projeto desenvolvido para fins acadêmicos.
