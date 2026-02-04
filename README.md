# 📦 Sistema de Controle de Estoque (Console)

Projeto simples em **Java** para gerenciamento de estoque via terminal, desenvolvido com foco em organização de código, regras de negócio e boas práticas de Programação Orientada a Objetos.

---

## 🎯 Objetivo
Permitir o cadastro, controle e visualização de produtos em um estoque, simulando um sistema básico utilizado em comércios de pequeno porte.

---

## 🛠️ Tecnologias utilizadas
- Java (JDK 17+)
- Programação Orientada a Objetos (POO)
- Collections (`ArrayList`)
- Entrada de dados com `Scanner`

---

## 📁 Estrutura do projeto

- src/
- ├── Main.java
- ├── Product.java
- └── StockManager.java


---

## 📄 Descrição das classes
- **Product**: representa um produto do estoque (id, nome, preço e quantidade).
- **StockManager**: contém toda a lógica de negócio do sistema.
- **Main**: responsável pela interação com o usuário via console.

---

## ⚙️ Funcionalidades
- Cadastrar produtos
- Listar produtos cadastrados
- Atualizar quantidade em estoque
- Remover produtos
- Identificar produtos com estoque baixo

---

## 📋 Regras de negócio
- Preço não pode ser negativo
- Quantidade não pode ser negativa
- IDs não podem se repetir
- Mensagens amigáveis para erros e validações

---

## ▶️ Como executar o projeto

### Pré-requisitos
- Java JDK 17 ou superior instalado

### Executando pelo terminal

- javac src/*.java
- java -cp src Main


Ou execute diretamente pelo botão ▶ do VS Code.