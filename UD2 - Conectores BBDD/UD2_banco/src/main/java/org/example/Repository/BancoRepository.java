package org.example.Repository;

import java.math.BigDecimal;

public class BancoRepository {


    void transferir(int origen, int destino, BigDecimal cantidad){

        // me conecto a la BBDD

        // Inicio transaccion

            // REFLEXION
            //¿Crees necesario comprobar cuentas de origen y destino? ¿Que casos puede haber raros?
            //¿Crees necesario comprobar si hay dinero suficiente en la cuenta de origen o permitimos saldo negativo?
            //¿Estas acciones deben estar dentro de la transaccion?

            // resta la cantidad de la cuenta origen,
                // Hago un UPDATE a la cuenta de origen
                // Comprobar ejecucion y sino throw new SQLException...;

            //la suma a la cuenta destino
                // Hago un UPDATE en la cuenta destino
                // Comprobar ejecucion y sino throw new SQLException...;

            //inserta el movimiento en registro_transferencia.
                // Hago un INSERT

        // Fin transaccion
            // Si va to do bien commit
            // Si va mal hacemos un rollback

    }


}
