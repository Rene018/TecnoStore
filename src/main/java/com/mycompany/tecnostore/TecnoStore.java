package com.mycompany.tecnostore;

import java.sql.Connection;
import persistencia.ConexionDB;

public class TecnoStore {
public static void main(String[] args) {
    Connection con = ConexionDB.conectar();
    if (con != null) {
        System.out.println("Conectado correctamente");
    }
    
           Menu menu = new Menu();
        menu.iniciar();
}

}
