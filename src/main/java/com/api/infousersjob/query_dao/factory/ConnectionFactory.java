package com.api.infousersjob.query_dao.factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    public Connection getConnection() {
        // Host base de datos <------ Recuerda cambiar la url
        String url = "jdbc:mysql://localhost/name_database?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"; 
        // Usuario de la base de datos <------ Recuerda cambiar el usuario
        String user = "root";
        // Contraseña de la base de datos <------ Recuerda cambiar la contraseña
        String password = ""; 

        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
