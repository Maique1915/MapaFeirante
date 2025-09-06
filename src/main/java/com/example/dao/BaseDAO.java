package com.example.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public abstract class BaseDAO<T, ID> {

    protected static final String JDBC_URL = "jdbc:mariadb://localhost:3306/feirantes";
    protected static final String DB_USER = "admin_mysql";
    protected static final String DB_PASSWORD = "123";

    public BaseDAO() {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load MariaDB JDBC Driver", e);
        }
    }

    protected Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
    }

    public abstract void insert(T entity) throws SQLException;
    public abstract void update(T entity) throws SQLException;
    public abstract void delete(ID id) throws SQLException;
    public abstract T getById(ID id) throws SQLException;
    public abstract List<T> getAll() throws SQLException;

    protected abstract T mapResultSetToEntity(ResultSet rs) throws SQLException;
}