# 📚 Research Paper Repository (Java JDBC Project)

## 📌 Project Description
The Research Paper Repository is a Java-based application developed using JDBC to manage and store research papers efficiently. It provides a centralized system to perform operations like adding, viewing, updating, deleting, and searching research papers.

---

## 🚀 Features
- ➕ Add new research papers
- 🔍 View all papers
- 🔎 Search papers by author
- ✏️ Update paper details
- ❌ Delete papers
- 🗄️ MySQL database integration
- 📋 Menu-driven console application

---

## 🛠️ Technologies Used
- Java (JDK 17+)
- JDBC (Java Database Connectivity)
- MySQL Database
- VS Code

---

## 🗄️ Database Structure

### Database Name:
research_repo

### Table: papers

```sql
CREATE TABLE papers (
    id INT AUTO_INCREMENT PRIMARY KEY, -- Unique ID
    title VARCHAR(255),                -- Paper title
    author VARCHAR(100),               -- Author name
    year INT,                          -- Publication year
    domain VARCHAR(100)                -- Field (AI, ML, etc.)
);
