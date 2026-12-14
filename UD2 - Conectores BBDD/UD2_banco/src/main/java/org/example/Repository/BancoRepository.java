package org.example.Repository;

import org.example.ConexionBD;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BancoRepository {


    public void transferir(int origen, int destino, BigDecimal cantidad) throws SQLException {

        // me conecto a la BBDD
        Connection connection = ConexionBD.getConexionBD();

        try{

            // Inicio transaccion
            connection.setAutoCommit(false);

            // REFLEXION
            //¿Crees necesario comprobar cuentas de origen y destino? ¿Que casos puede haber raros?
            //¿Crees necesario comprobar si hay dinero suficiente en la cuenta de origen o permitimos saldo negativo?
            //¿Estas acciones deben estar dentro de la transaccion?


            // resta la cantidad de la cuenta origen,
            PreparedStatement psOrigen = connection.prepareStatement(
                    "UPDATE cuenta SET saldo = saldo - ? WHERE id = ?");
            psOrigen.setBigDecimal(1, cantidad);
            psOrigen.setInt(2, origen);

            if(psOrigen.executeUpdate() != 1)
                throw new SQLException("Error en la cuenta origen");

            //la suma a la cuenta destino
            PreparedStatement psDestino = connection.prepareStatement(
                    "UPDATE cuenta SET saldo = saldo + ? WHERE id = ?");
            psDestino.setBigDecimal(1, cantidad);
            psDestino.setInt(2, destino);

            if(psDestino.executeUpdate() != 1)
                throw new SQLException("Error en la cuenta destino");

            //inserta el movimiento en registro_transferencia.
            PreparedStatement psRegistro = connection.prepareStatement(
                    "INSERT INTO registro_transferencia (id_origen, id_destino, cantidad) VALUES (?,?,?)");
            psRegistro.setInt(1, origen);
            psRegistro.setInt(2, destino);
            psRegistro.setBigDecimal(3, cantidad);

            // ¿Necesito revisar si ha ido bien?
            psRegistro.executeUpdate();

            // Si va to do bien commit
            connection.commit();
            System.out.println("Ha ido todo bien");

        } catch (SQLException e) {
            // Si va mal hacemos un rollback
            connection.rollback();
            System.out.println("Error en la aplicación - Hacemos rollback: "+e.getMessage());
        } finally {
            // Fin transaccion
            connection.setAutoCommit(true);
            connection.close();
        }



    }


}
