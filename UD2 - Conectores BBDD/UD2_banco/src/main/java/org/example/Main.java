package org.example;

import org.example.Repository.BancoRepository;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {

        // Me conecto a la BBDD (version static)
        Connection conexionBD = ConexionBD.getConexionBD();

        // Invocar la transferencia y comprobar
        BancoRepository bancoRepository = new BancoRepository();
        bancoRepository.transferir(1,232, BigDecimal.valueOf(100));
    }
}