# SistemaCafeteria-TrabalhoFinal-POO
Sistema de gerenciamento de uma cafeteria desenvolvido em Java e MySQL para a disciplina de Programação Orientada a Objetos. - IFC - Nicholas Moraes Souza

# Sistema de Gerenciamento de uma Cafeteria

Trabalho final da disciplina de Programação Orientada a Objetos I.

**Aluno:** Nicholas Moraes Souza  
**Curso:** Ciência da Computação - 2 Fase 
**Instituição:** Instituto Federal Catarinense - IFC  
**Professor:** Rodrigo Curvêllo

## Descrição

Sistema desenvolvido em Java com banco de dados MySQL, com foco em auxiliar no gerenciamento de uma cafeteria.

## Funcionalidades

- Cadastro de clientes, funcionários e fornecedores;
- Cadastro de produtos e ingredientes;
- Controle de estoque;
- Registro de pedidos e vendas;
- Histórico de compras dos clientes;
- Relatórios de faturamento diário, semanal e mensal;
- Ranking de produtos mais vendidos;
- Relatórios de vendas por forma de pagamento;
- Alertas de estoque baixo ou esgotado;
- Gráficos apresentados no console.

## Tecnologias utilizadas

- Java
- MySQL
- JDBC
- Eclipse IDE
- PlantUML

## Organização do projeto

- BO: regras de negócio;
- DAO: acesso ao banco de dados;
- DTO: classes que representam os dados;
- Conexao: conexão com o MySQL;
- Main: execução e menus do sistema;
- Interfaces: operações de persistência;
- bd: scripts do banco de dados;
- docs: diagramas e apresentação.

## Como executar

1. Baixar e extrair o projeto.
2. Instalar o Java, o Eclipse e o MySQL Server.
   O ambiente testado utiliza Java 26 e MySQL 8.4.
3. Executar os seguintes arquivos no MySQL, na ordem:
   - src/bd/script.sql
   - src/bd/popular.sql
   - src/bd/conferir.sql
   Utilize uma base nova para a carga inicial.
4. Criar a pasta src/lib, caso não exista, e colocar
   o arquivo mysql-connector-j-26.10.0.jar nela. (Baixar o connector caso nao possuir)
5. Importar o projeto no Eclipse utilizando:
   File > Import > Existing Projects into Workspace.
6. Configurar o usuário e a senha do MySQL no arquivo
   src/com/classes/Conexao/Conexao.java.
7. Executar a classe Main.java como Java Application.

A senha do banco de dados não está incluída no repositório.

## Na Pasta docs:

- Diagrama de classes;
- Diagrama de persistência;
- Diagrama entidade-relacionamento;
- Diagrama de classes completo;
- Arquivos PlantUML;
- Apresentação do trabalho.

O banco de dados utiliza informações fictícias para demonstrar o funcionamento da aplicação.

