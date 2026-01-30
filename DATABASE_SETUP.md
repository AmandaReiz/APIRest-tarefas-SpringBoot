# Setup do Banco de Dados

## Para quando instalar MySQL no futuro:

### 1. Conectar no MySQL
```bash
mysql -u root -p
# Digite a senha que você definiu na instalação
```

### 2. Criar o Database
```sql
CREATE DATABASE todolist_db;
```

### 3. Verificar se foi criado
```sql
SHOW DATABASES;
```

### 4. Entrar no database
```sql
USE todolist_db;
```

### 5. Ver as tabelas (após rodar a aplicação)
```sql
SHOW TABLES;
```

### 6. Sair do MySQL
```sql
EXIT;
```

---

## Configuração no `application.properties`

Quando instalar MySQL, descomente/adicione isso:

```properties
# MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/todolist_db
spring.datasource.username=root
spring.datasource.password=sua_senha
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

E remova H2 do `pom.xml`

---

## Observações:
- ✅ O Hibernate cria as TABELAS automaticamente
- ⚠️ Você cria o DATABASE manualmente
- 📌 Por enquanto usar H2 (em memória, sem instalação)
