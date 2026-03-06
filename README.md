# Sistema de Cadastro de Estudantes

## Descrição

API REST desenvolvida com **Spring Boot** para simular um sistema simples de cadastro de estudantes.

O sistema permite consultar informações sobre o sistema, cursos disponíveis e estudantes cadastrados.

Os dados utilizados são **hardcoded**, ou seja, estão fixos no código e não utilizam banco de dados.

---

# Endpoints Disponíveis

## 1 - Informações do Sistema

**Rota**

```
GET /api/sistema/info
```

**Descrição**

Retorna informações sobre o sistema.

**Exemplo**

```
http://localhost:8080/api/sistema/info
```

---

## 2 - Listar Cursos

**Rota**

```
GET /api/cursos
```

**Descrição**

Retorna uma lista com cursos disponíveis.

**Exemplo**

```
http://localhost:8080/api/cursos
```

---

## 3 - Buscar Curso por ID

**Rota**

```
GET /api/cursos/{id}
```

**Descrição**

Retorna o nome do curso correspondente ao ID informado.

**Exemplo**

```
http://localhost:8080/api/cursos/1
```

---

## 4 - Buscar Estudante por Matrícula

**Rota**

```
GET /api/estudantes/{matricula}
```

**Descrição**

Retorna informações de um estudante.

**Exemplo**

```
http://localhost:8080/api/estudantes/2024001
```

---

## 5 - Endpoint Criativo (Buscar estudantes por curso)

**Rota**

```
GET /api/estudantes/curso/{curso}
```

**Descrição**

Retorna estudantes que pertencem ao curso informado.

**Exemplo**

```
http://localhost:8080/api/estudantes/curso/Engenharia
```

---

# Como executar o projeto

1. Abrir o projeto no **IntelliJ IDEA**
2. Executar a classe:

```
SistemaEstudantesApplication
```

3. A aplicação iniciará em:

```
http://localhost:8080
```

---

# Tecnologias utilizadas

* Java
* Spring Boot
* Maven

---

# Autor

Nome: Alessandra Gomes
Matrícula: 20246536
