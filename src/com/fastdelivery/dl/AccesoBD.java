package com.fastdelivery.dl;

import java.sql.*;

public class AccesoBD {

    private Connection conexion;
    private Statement statement;
    private PreparedStatement preparedStatement;

    public AccesoBD(String direccion, String usuario, String contrasenia) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conexion = DriverManager.getConnection(direccion, usuario, contrasenia);
    }

    public void ejecutarStatement(String statement) throws SQLException {
        this.statement = conexion.createStatement();
        this.statement.executeUpdate(statement);
    }

    // Método para inserciones que requieran obtener el ID generado
    public ResultSet ejecutarStatementYObtenerId(String query, Object... params) throws SQLException {
        preparedStatement = conexion.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
        for (int i = 0; i < params.length; i++) {
            preparedStatement.setObject(i + 1, params[i]);
        }
        preparedStatement.executeUpdate();
        return preparedStatement.getGeneratedKeys();
    }

    public void ejecutarStatement(String statement, Object... params) throws SQLException {
        preparedStatement = conexion.prepareStatement(statement);
        for (int i = 0; i < params.length; i++) {
            preparedStatement.setObject(i + 1, params[i]);
        }
        preparedStatement.executeUpdate();
    }

    public ResultSet ejecutarQuery(String query, Object... params) throws SQLException {
        preparedStatement = conexion.prepareStatement(query);
        for (int i = 0; i < params.length; i++) {
            preparedStatement.setObject(i + 1, params[i]);
        }
        return preparedStatement.executeQuery();
    }

    public ResultSet ejecutarQuery(String query) throws SQLException {
        this.statement = conexion.createStatement();
        return this.statement.executeQuery(query);
    }
}
