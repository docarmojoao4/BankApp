# 🏦 BankApp

Aplicação de console desenvolvida em Java para simular operações bancárias básicas, utilizando conceitos de Programação Orientada a Objetos e coleções da linguagem.

---

## 📌 Objetivo

O objetivo do projeto é praticar:

* Programação Orientada a Objetos (POO)
* Sobrescrita de `equals()` e `hashCode()`
* Uso de `HashSet`
* Tratamento de exceções personalizadas
* Regras de negócio
* Interação com usuário via `Scanner`

---

## 🛠 Funcionalidades

O sistema permite:

1. ✅ Cadastrar cliente
2. ✅ Abrir conta corrente
3. ✅ Depositar valor
4. ✅ Sacar valor
5. ✅ Transferir entre contas
6. ✅ Listar contas cadastradas
7. ✅ Consultar informações de uma conta
8. ✅ Encerrar aplicação

---

## 🧱 Estrutura do Projeto

### 📦 Pacote `dominio`

* `Cliente`
* `Conta` (classe base)
* `ContaCorrente` (herda de Conta)
* `RegraDeNegocioException` (exceção personalizada)

### 📦 Pacote `main`

* `BankApp` → Classe principal responsável pelo menu e controle do fluxo da aplicação

---

## 🧠 Regras de Negócio Implementadas

* Não permite cadastrar dois clientes com o mesmo CPF
* Não permite abrir duas contas com o mesmo número
* Um cliente só pode possuir uma conta corrente
* Não permite operações em contas inexistentes
* Validação via exceção personalizada (`RegraDeNegocioException`)

---

## 🗂 Estruturas Utilizadas

```java
private static HashSet<Cliente> clientes;
private static HashSet<Conta> contas;
```

### Por que `HashSet`?

* Evita duplicidade
* Utiliza `hashCode()` + `equals()`
* Melhora desempenho em buscas comparado a listas simples

A classe `Conta` possui sobrescrita de `equals()` e `hashCode()` baseada no número da conta.

---

## ▶️ Como Executar

1. Compile o projeto
2. Execute a classe `BankApp`
3. Utilize o menu interativo para realizar operações

A aplicação roda inteiramente no console.

---

## ⚠️ Observações

* Os dados são armazenados apenas em memória
* Ao encerrar o programa, todas as informações são perdidas
* Não há integração com banco de dados nesta versão

---

## 🚀 Possíveis Melhorias Futuras

* Integração com banco de dados (JDBC / JPA)
* Uso de `HashMap` para indexação por número da conta
* Separação em camadas (Service / Repository)
* Interface gráfica
* API REST

---

## 👨‍💻 Autor

Projeto desenvolvido para fins de estudo e prática de Java.

---

## 📚 Conceitos Trabalhados

* Encapsulamento
* Herança
* Polimorfismo
* Sobrescrita de métodos
* Coleções Java
* Tratamento de exceções
* Validação de regras de negócio

---

💡 Projeto ideal para consolidar fundamentos antes de evoluir para Spring Boot ou integração com banco de dados.
