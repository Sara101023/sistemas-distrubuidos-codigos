package com.mycompany.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class App {
    public static void main(String[] args) {
        // Reemplaza estos valores con los datos reales de tu instancia
        String instanceConnectionName = "ID_TU_PROYECTO:REGION:ID_instancia_SQL";
        String databaseName = "Biblioteca";
        String username = "root";
        String password = "TuContraseñaSegura";

        // Cadena de conexión usando el conector de socket de Cloud SQL para Java
        String jdbcUrl = String.format(
            "jdbc:mysql://google/%s?cloudSqlInstance=%s&socketFactory=com.google.cloud.sql.mysql.SocketFactory&useSSL=false",
            databaseName, instanceConnectionName);

        try (Connection conn = DriverManager.getConnection(jdbcUrl, username, password)) {
            String sql = "SELECT id_usuario, nombre, correo, fecha_registro FROM Usuarios";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                System.out.println("Usuario: " + rs.getString("nombre") + ", Email: " + rs.getString("correo"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
