package org.example;

import org.example.Model.Producto;
import org.example.Repository.ProductoRepository;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Inicializo el repository
        ProductoRepository pRepo = new ProductoRepository();

        // Buscar todos
        /*List<Producto> productosDevueltos = pRepo.findAll();
        for (Producto p: productosDevueltos) {
            System.out.println(p.toString());
        }*/
        // Lo mismo con menos lineas
        //pRepo.findAll().forEach(System.out::println);

        // Buscar uno dado
        //System.out.println("### Buscando un producto por ID ###");
        //System.out.println(pRepo.findById(1));

        // Buscar por nombre
        //System.out.println("### Buscando un producto por Nombre ###");
        //pRepo.findByNombre("%Camiseta%").forEach(System.out::println);

        // Probamos el insert
        //int idDevuelta = pRepo.insertar(new Producto("monitor", new BigDecimal(75.04), "un monitor muy bonito"));
        //System.out.println(idDevuelta);

        // Probamos el update
        //pRepo.actualizarPrecio(23, new BigDecimal(34.90));

        // Probamos el delete
        //System.out.println(pRepo.borrar(23));

    }
}