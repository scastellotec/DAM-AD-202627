package org.example;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {

        // Me conecto a la BBDD (version static)
        Connection conexionBD = ConexionBD.getConexionBD();

        // Invocar la transferencia y comprobar

    }
}