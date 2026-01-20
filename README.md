# FilEQL

FilEQL is a simple file-based SQL query engine written in Java. It provides a command-line interface to interact with a file-based database system.

## Features

*   **DCL (Data Control Language):** GRANT, REVOKE
*   **DDL (Data Definition Language):** CREATE, ALTER, DROP, RENAME
*   **DML (Data Manipulation Language):** INSERT, UPDATE, DELETE
*   **DQL (Data Query Language):** SELECT
*   **TCL (Transaction Control Language):** COMMIT, ROLLBACK

## Getting Started

To get started with FilEQL, compile and run the `main.java` file. This will start the CLI, where you can enter SQL-like commands.

```bash
javac main.java
java main
```

## Project Structure

*   `main.java`: The main entry point of the application.
*   `CategoryOfQuery/`: This directory contains interfaces for different types of SQL queries (DCL, DDL, DML, DQL, TCL).
