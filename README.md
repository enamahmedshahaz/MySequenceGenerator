# Sequence Generator (Java + JDBC)

## 📌 Overview
This project implements a database-backed sequence generator for generating unique IDs like:
- ORDER-0001
- USER-0003

## ⚙️ Tech Stack
- Java (Core)
- JDBC
- MySQL

## 🚀 Features
- Thread-safe sequence generation
- Supports multiple sequence types
- Clean architecture



## ▶️ How to Run
1. Create the `sequences` table in MySQL:
```sql
CREATE TABLE sequences (
    name VARCHAR(50) PRIMARY KEY,
    value BIGINT NOT NULL
);
```
2. Configure DB in `DataSourceFactory.java`( Set `user`, `password` and `databaseName`)
3. Run `Main.java`


