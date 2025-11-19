# 🐶 PetShop – Sistema Simples com Testes Automatizados

Projeto desenvolvido para a disciplina **Gestão da Qualidade – Ciência da Computação (2025/2)**, com foco na implementação de **testes unitários automatizados** utilizando **JUnit 5** e na organização do repositório seguindo o fluxo de versionamento **Gitflow**.


## Objetivo do Projeto

O objetivo do projeto é um sistema de petshop simples sem interface, contendo:
- Modelos: **Pet**, **Serviço** e **Atendimento**
- Serviços no **AtendimentoService** e **Service**
- Contem **8 testes unitários** para validar comportamentos, regras e erros

---

## Estrutura do Projeto
<img width="433" height="532" alt="Screenshot 2025-11-18 210005" src="https://github.com/user-attachments/assets/49e79474-ba06-4af6-8e47-e88ba3a7dc08" />

---

## Tecnologias Utilizadas

- **Java 21**
- **Spring Boot (somente estrutura)**
- **JUnit 5** – Framework de testes
- **Maven** – Gerenciamento de dependências
- **IntelliJ IDEA** – IDE principal
- **Git + Gitflow** – Controle de versão


## Testes Implementados (8 Testes Unitários)

Os testes cobrem:

**1. IdadeNegativa** -  Impedir criação de pet com idade negativa
   
**2. PrecoInvalido** - Impede que o serviço seja criado com preço negativo
   
**3. ServicoValido** - Verifica se a criação do serviço está correta
  
**4. TesteAtendimentoListaVazia** - Impede que o Atendimento esteja com lista vazia
   
**5. TesteAtendimentoValido** - Cria atendimento com pet válidos
   
**6. TesteCalculoTotalAtendimentos** - Verifica se o cálculo correto do valor total dos serviços está correto
    
**7. TesteCriarPetValido** -  Verifica se na criação do pet os dados são validos
    
**8. TestePetFilhoteNaoTosa** - Pet filhote não pode fazer tosa, verifica se a idade do pet corresponde a um filhote impedindo do serviço tosa proceder.  

Todos os testes utilizam **JUnit 5** e assertions como `assertEquals`, `assertThrows`, `assertFalse`, `assertTrue` etc. Garantindo que o codigo funcione, evitando bugs e validando exeções com padrões.

---

##  Gitflow Utilizado

O fluxo de versionamento seguiu o padrão:

- `main` -> versão final
- `release` -> versão do projeto estável
- `develop` -> desenvolvimento ativo
  
- **Cada integração do código criado em uma branch separada:**                                  
  `feature/model`                                                                               
  `feature/servico`
- **Cada teste criado em uma branch separada:**  
  `feature/teste`  
  `feature/teste`
  
- Após concluir cada feature → Pull Request → merge para develop  

Esse formato garante rastreabilidade, organização e boas práticas de versionamento.

##  Como Executar os Testes

Dentro do Intellij -> Clique no botão "test" --> Run Tests.

Todos os testes são executados automaticamente pelo JUnit 5.

## Domínio da Aplicação

O sistema simula parte do funcionamento de Atendimento em um **PetShop**, permitindo:

- Registrar pets  
- Registrar serviços como banho, tosa, etc.  
- Criar atendimentos com lista de serviços.  
- Calcular o valor total.
- Verificar se um pet pode fazer determinado serviço (ex.: filhote não pode tosa).

**Regras de Negocio**
- Validação de dados Obrigatórios : Verificação do nome, idade e criação do pet;
- Cálculo correto e retorno dos valores do serviço corretos
- Validar se o atendimento e a seleção dos objetos foram corretamente adicionadas
- Validar se o pet tem idade suficiente para o serviço 
---
## 👩🏻‍💻 Autores

Projeto desenvolvido por:

- [Hiago Augusto]  
- [Maria Eduarda Marques]  



