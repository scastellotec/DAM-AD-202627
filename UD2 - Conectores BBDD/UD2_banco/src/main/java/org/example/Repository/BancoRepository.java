package org.example.Repository;

import java.math.BigDecimal;

public class BancoRepository {


    void transferir(int origen, int destino, BigDecimal cantidad){

        // me conecto a la BBDD

        // Inicio transaccion

            // resta la cantidad de la cuenta origen,
                // Hago un UPDATE a la cuenta de origen

            //la suma a la cuenta destino
                // Hago un UPDATE en la cuenta destino

            //inserta el movimiento en registro_transferencia.
                // Hago un INSERT

        // Fin transaccion
            // Si va todo bien commit
            // Si va mal hacemos un rollback

    }


}
