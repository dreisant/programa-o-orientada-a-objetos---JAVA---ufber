# UFBER - Sistema de Gestão de Corridas Acadêmicas

Projeto final desenvolvido para a disciplina de Programação Orientada a Objetos (POO). [cite_start]O **UFBER** é um sistema de gestão de corridas e entregas focado no ambiente acadêmico da Universidade Federal da Bahia (UFBA)[cite: 1, 5].

## 📋 Sobre o Projeto
O sistema simula um aplicativo de transporte com três modalidades principais de serviço:
* [cite_start]**Passageiro (Pro-labore):** Corridas tradicionais com motoristas contratados[cite: 1].
* [cite_start]**Carona:** Compartilhamento de viagens entre colegas da universidade[cite: 1, 9].
* [cite_start]**Item/Mercadoria:** Serviço de entrega de objetos (ex: esquecer um pendrive em casa)[cite: 1, 10].

O projeto foi construído de forma incremental, aplicando conceitos fundamentais de POO como **Encapsulamento**, **Herança**, **Polimorfismo** e **Interfaces**.

## 🚀 Funcionalidades
* **Cadastro de Usuários:**
    * [cite_start]**Clientes:** Com nome, telefone e CPF[cite: 2].
    * [cite_start]**Motoristas:** Com vínculo de veículo (Carro ou Moto) e tipo de contrato (Pro-labore ou Carona)[cite: 3, 14].
    * [cite_start]**Administrador:** Gerenciamento de usuários e rotas[cite: 34].
* **Gestão de Corridas:**
    * [cite_start]Cálculo automático do valor da corrida com base na distância e tipo de veículo[cite: 27].
    * [cite_start]Fatores de multiplicação específicos para motos e carros em diferentes modalidades[cite: 28].
    * [cite_start]Sistema de "contribuição voluntária" por km para corridas do tipo Carona[cite: 66].
* **Rotas Pré-definidas:**
    * [cite_start]Integração entre os campi da UFBA (Federação, Ondina, Canela) e residência do usuário[cite: 6].
* [cite_start]**Histórico:** Visualização detalhada de todas as corridas realizadas pelo cliente[cite: 30].

## 🛠️ Tecnologias Utilizadas
* **Linguagem:** Java
* **IDE Original:** BlueJ (Portado para VS Code)
* **Conceitos:**
    * [cite_start]Diagramas UML [cite: 19]
    * [cite_start]Coleções (`ArrayList`) [cite: 26]
    * [cite_start]Classes Abstratas e Interfaces (`IAdministrador`) [cite: 57, 68]
    * Tratamento de Exceções e Regras de Negócio

## 📂 Estrutura do Projeto
[cite_start]O código está organizado em dois pacotes principais[cite: 32]:
* `sistema`: Contém as entidades principais (Ufber, Trajetos, Corridas).
* `gerenciamento`: Contém a lógica administrativa (Administrador, Cadastro).

---
*Desenvolvido como requisito avaliativo da disciplina de POO.*