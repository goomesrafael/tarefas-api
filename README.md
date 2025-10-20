# 🧾 Tarefas API – Spring Boot + MySQL

API desenvolvida em **Java Spring Boot** para o gerenciamento de tarefas, com operações de **CRUD completo** (criar, listar, atualizar e remover).  
Banco de dados utilizado: **MySQL**, com persistência via **Spring Data JPA**.

---

## 🚀 Tecnologias Utilizadas
- Java 17  
- Spring Boot 3.5.6  
- Spring Web  
- Spring Data JPA  
- MySQL Connector  
- Maven  
- Postman (para testes)

---

## ⚙️ Configuração do Ambiente

### 1️⃣ Banco de Dados MySQL
```sql
CREATE DATABASE tarefasdb;

CREATE USER 'tarefas_user'@'localhost' IDENTIFIED BY 'sua_senha';
GRANT ALL PRIVILEGES ON tarefasdb.* TO 'tarefas_user'@'localhost';
FLUSH PRIVILEGES;
```

### 2️⃣ Variáveis de Ambiente
```powershell
$env:SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/tarefasdb?allowPublicKeyRetrieval=true&useSSL=false"
$env:SPRING_DATASOURCE_USERNAME="tarefas_user"
$env:SPRING_DATASOURCE_PASSWORD="sua_senha"
```

### 3️⃣ Executar o projeto
```bash
mvn spring-boot:run
```
O servidor será iniciado em:  
**http://localhost:8080**

---

## 🧩 Endpoints da API

| Método | Endpoint | Descrição |
|:-------:|-----------|-----------|
| **GET** | `/api/tarefas` | Lista todas as tarefas |
| **GET** | `/api/tarefas/{id}` | Busca uma tarefa pelo ID |
| **POST** | `/api/tarefas` | Cria uma nova tarefa |
| **PUT** | `/api/tarefas/{id}` | Atualiza uma tarefa existente |
| **DELETE** | `/api/tarefas/{id}` | Remove uma tarefa |

---

## 🧪 Testes Realizados no Postman

### ✅ Teste 1 – Inserir Tarefas
**POST /api/tarefas**
```json
[
  {
    "nome": "Desenvolvimento da API",
    "dataEntrega": "2025-12-12",
    "responsavel": "Rafael Gomes Rodrigues RU 4755316"
  },
  {
    "nome": "Revisar testes",
    "dataEntrega": "2025-10-30",
    "responsavel": "Carlos"
  },
  {
    "nome": "Documentar endpoints",
    "dataEntrega": "2025-11-05",
    "responsavel": "Mariana"
  }
]
```

### ✅ Teste 2 – Listar todas as tarefas
**GET /api/tarefas**

### ✅ Teste 3 – Atualizar tarefa
**PUT /api/tarefas/1**
```json
{
  "nome": "Desenvolvimento da API - Fase 2",
  "dataEntrega": "2025-12-20",
  "responsavel": "Rafael Gomes Rodrigues RU 4755316"
}
```

### ✅ Teste 4 – Excluir tarefa
**DELETE /api/tarefas/1**

---

## ⚠️ Possíveis Erros e Soluções

| Erro | Solução |
|------|----------|
| `Public Key Retrieval is not allowed` | Adicione `?allowPublicKeyRetrieval=true&useSSL=false` na URL |
| `Cannot determine Dialect` | Verifique se o MySQL está rodando e o schema existe |
| `Access denied for user` | Confirme usuário/senha e permissões no MySQL |

---

## 👨‍💻 Autor
**Rafael Gomes Rodrigues**  
📧 [rafaelgr2009@gmail.com](mailto:rafaelgr2009@gmail.com)  
📘 [GitHub: goomesrafael](https://github.com/goomesrafael)

---

## ✅ Status
✔️ Projeto finalizado e testado com sucesso no Postman.  
📅 Entrega: Outubro/2025.

---

## 📄 Licença
Este projeto é de uso educacional e pode ser reutilizado para fins de estudo.
