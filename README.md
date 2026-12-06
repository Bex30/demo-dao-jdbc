# Demo DAO JDBC

Repositório desenvolvido durante o curso de Java do **Nélio Alves**, com o objetivo de praticar acesso a bancos de dados utilizando JDBC, MySQL e o padrão de projeto DAO (Data Access Object).

O projeto demonstra como estruturar o acesso ao banco de dados em Java, separando as entidades, interfaces DAO e suas respectivas implementações JDBC.

## Tecnologias utilizadas

- Java
- JDBC (Java Database Connectivity)
- MySQL
- MySQL Connector/J
- IntelliJ IDEA

## Conceitos praticados

- Conexão entre Java e MySQL utilizando JDBC;
- Gerenciamento de conexões com `DriverManager`;
- Execução de comandos SQL com `PreparedStatement`;
- Recuperação de dados com `ResultSet`;
- Operações CRUD (Create, Read, Update e Delete);
- Recuperação de chaves geradas pelo banco de dados;
- Implementação do padrão DAO;
- Separação entre entidades, interfaces e implementações;
- Consultas utilizando `INNER JOIN`;
- Tratamento de exceções relacionadas ao banco de dados;
- Utilização de Collections (`List`, `Map` e `HashMap`);
- Relacionamento entre entidades.

## Estrutura do projeto

```text
src/
├── Application/
│   ├── Program.java
│   └── Program2.java
│
├── db/
│   ├── DB.java
│   ├── DbException.java
│   └── DbIntegrityException.java
│
└── model/
    ├── dao/
    │   ├── DaoFactory.java
    │   ├── SellerDao.java
    │   ├── DepartmentDao.java
    │   └── impl/
    │       ├── SellerDaoJDBC.java
    │       └── DepartmentDaoJDBC.java
    │
    └── entities/
        ├── Seller.java
        └── Department.java
```

## Banco de dados

O projeto utiliza o MySQL e o banco de dados `coursejdbc`.

As entidades trabalhadas são:

- **Seller:** representa os vendedores, com informações como nome, e-mail, data de nascimento, salário-base e departamento.
- **Department:** representa os departamentos aos quais os vendedores estão associados.

As implementações DAO realizam operações de consulta, inserção, atualização e exclusão nessas entidades.

## Configuração da conexão

A conexão é configurada por meio de um arquivo `db.properties`, utilizado pela classe `DB`.

Exemplo de configuração:

```properties
user=SEU_USUARIO
password=SUA_SENHA
dburl=jdbc:mysql://localhost:3306/coursejdbc
useSSL=false
```

O projeto utiliza o **MySQL Connector/J**, driver responsável por estabelecer a comunicação entre a aplicação Java e o banco MySQL.

O driver foi adicionado manualmente às dependências do projeto, sem utilização do Maven.

## Execução

Para executar os exemplos:

1. Instale o Java e o MySQL.
2. Crie o banco de dados `coursejdbc`.
3. Configure as tabelas `seller` e `department`, com as colunas esperadas pelas implementações DAO.
4. Adicione o MySQL Connector/J às dependências do projeto.
5. Configure o arquivo `db.properties`.
6. Execute as classes `Program.java` ou `Program2.java`, no pacote `Application`.

## Objetivo de aprendizagem

Este repositório faz parte da minha jornada de aprendizado em desenvolvimento Back-end com Java.

O foco é consolidar os fundamentos de acesso a banco de dados, JDBC e organização de código utilizando o padrão DAO, como preparação para os próximos estudos em desenvolvimento de aplicações com Spring Boot.
