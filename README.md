# ☣️ Último Dia — Preparação para o Apocalipse Zumbi

> O apocalipse está próximo. Você está preparado para sobreviver?

## 📖 Sobre o projeto

**Último Dia** é um sistema de gerenciamento de sobrevivência desenvolvido em Java, com o objetivo de permitir que diferentes sobreviventes organizem seus recursos e preparem seus inventários para enfrentar um apocalipse zumbi.

Por meio de uma aplicação executada no terminal, os usuários poderão cadastrar sobreviventes, gerenciar armas, suprimentos e equipamentos, além de montar e consultar seus próprios inventários.

O projeto tem como finalidade aplicar conceitos fundamentais de **Programação Orientada a Objetos (POO)**, como encapsulamento, herança e associação entre classes, além de trabalhar com persistência de dados utilizando MySQL.

## 🎯 Objetivos

- Desenvolver uma aplicação Java utilizando Programação Orientada a Objetos.
- Implementar herança e relacionamento entre classes.
- Criar uma conexão com banco de dados MySQL utilizando JDBC.
- Implementar operações CRUD (Create, Read, Update e Delete).
- Permitir que diferentes sobreviventes organizem seus próprios inventários.
- Praticar organização de código e modelagem de sistemas.

## ⚙️ Funcionalidades

### 👤 Gerenciamento de sobreviventes
- Cadastrar sobreviventes.
- Listar sobreviventes cadastrados.
- Consultar sobrevivente por identificador.
- Atualizar informações.
- Remover sobreviventes.

### 🔫 Gerenciamento de armas
- Cadastrar armas.
- Listar armas disponíveis.
- Consultar informações de uma arma.
- Atualizar informações.
- Remover armas.

### 🥫 Gerenciamento de suprimentos
- Cadastrar alimentos, água, medicamentos e outros recursos.
- Listar suprimentos disponíveis.
- Atualizar informações.
- Remover suprimentos.

### 🎒 Gerenciamento de equipamentos
- Cadastrar equipamentos de sobrevivência.
- Listar equipamentos disponíveis.
- Atualizar informações.
- Remover equipamentos.

### 🎒 Gerenciamento de inventário
- Adicionar itens ao inventário de um sobrevivente.
- Consultar os itens de cada sobrevivente.
- Remover itens do inventário.
- Consultar quantidades disponíveis.

## 🧬 Estrutura das classes

O projeto utiliza herança para organizar os diferentes tipos de itens.

```text
                 Item
                  |
       +----------+----------+
       |          |          |
      Arma    Suprimento  Equipamento


             Sobrevivente
                  |
              Inventário
                  |
                 Item
```

### Principais classes

| Classe | Responsabilidade |
|---|---|
| `Sobrevivente` | Representa os personagens cadastrados |
| `Item` | Classe base dos itens |
| `Arma` | Representa armas disponíveis |
| `Suprimento` | Representa recursos de sobrevivência |
| `Equipamento` | Representa equipamentos |
| `Inventario` | Organiza os itens de cada sobrevivente |

## 🛠️ Tecnologias utilizadas

- **Java:** linguagem principal do projeto.
- **MySQL:** gerenciamento e armazenamento dos dados.
- **JDBC:** comunicação entre Java e MySQL.
- **UML:** modelagem e representação das classes e relacionamentos.
- **Git e GitHub:** versionamento e gerenciamento do código-fonte.

## 📂 Organização do projeto

```text
UltimoDia/
│
├── src/
│   ├── main/
│   │   └── Main.java
│   │
│   ├── model/
│   │   ├── Sobrevivente.java
│   │   ├── Item.java
│   │   ├── Arma.java
│   │   ├── Suprimento.java
│   │   ├── Equipamento.java
│   │   └── Inventario.java
│   │
│   ├── dao/
│   ├── database/
│   └── service/
│
├── database/
│   └── script.sql
│
└── README.md
```

*Estrutura inicial sugerida, sujeita a alterações durante o desenvolvimento.*

## 🗄️ Banco de dados

O sistema utilizará MySQL para armazenar as informações dos sobreviventes e seus respectivos recursos.

As principais entidades previstas são:

- Sobreviventes.
- Itens.
- Armas.
- Suprimentos.
- Equipamentos.
- Inventários.

Os relacionamentos serão definidos por meio de chaves primárias e estrangeiras, garantindo a integridade dos dados.

## 🚀 Como executar

Para executar o projeto, serão necessários:

1. Java JDK instalado.
2. MySQL instalado e configurado.
3. Driver JDBC do MySQL.
4. Uma IDE Java ou ambiente de desenvolvimento compatível.

As instruções detalhadas de instalação, configuração do banco de dados e execução serão adicionadas conforme o desenvolvimento do projeto.

## 📌 Status do projeto

🚧 Em desenvolvimento.

Novas funcionalidades e melhorias serão implementadas progressivamente.

---

**☣️ Último Dia — Sua sobrevivência começa com a preparação.**
