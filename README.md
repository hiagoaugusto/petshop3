README.md – Projeto PetShop
Descrição do Projeto

Este projeto é uma aplicação simples desenvolvida para a disciplina de Gestão da Qualidade, com foco na criação e execução de testes unitários automatizados.
A aplicação simula o funcionamento básico de um PetShop, incluindo pets, serviços e atendimentos.

O objetivo principal do trabalho é aplicar testes unitários utilizando o framework JUnit 5 e usar boas práticas de versionamento com o Gitflow.

Domínio da Aplicação
Pet

Representa o animal atendido no PetShop.
Possui:

Nome

Idade

Tipo

Validação: idade não pode ser negativa.

Servico

Representa um serviço realizado no pet.
Possui:

ID

Nome

Preço

Validação: preço não pode ser negativo.

Atendimento

Representa um atendimento realizado para um pet.
Possui:

Pet

Lista de serviços

Valor total calculado automaticamente

Validações:

Pet não pode ser nulo

Lista de serviços não pode ser vazia

AtendimentoService

Contém regras de negócio do sistema, incluindo:

Criar atendimentos

Calcular total de serviços

Verificar se o pet pode realizar determinado serviço

Testes Automatizados (JUnit 5)

Foram criados 8 testes unitários cobrindo:

Criação válida de Pet

Exceção para idade inválida

Criação válida de Serviço

Exceção para preço negativo

Criação válida de Atendimento

Exceção para lista vazia de serviços

Cálculo correto do valor total

Regra que impede filhotes de realizarem tosa

Todos os testes estão localizados em:
src/test/java/

Frameworks e Tecnologias Utilizadas

Java 21

JUnit 5

Maven

Spring Boot (estrutura básica do projeto)

Git com Gitflow

Gitflow Utilizado

O projeto utilizou o fluxo Gitflow com as seguintes branches:

main: versão estável

develop: desenvolvimento contínuo

feature/: criação de funcionalidades e testes

release/: preparação da versão final

hotfix/: correções urgentes, caso necessárias

Como Executar os Testes
Requisitos

Java instalado

Maven instalado

Executar todos os testes
mvn test

Executar um teste específico
mvn -Dtest=NomeDoTeste test

Execução da Aplicação (opcional)

A aplicação não possui interface visual.
Para iniciar o projeto:

mvn spring-boot:run

Autores
Hiago Augusto e Maria Eduarda Marques
