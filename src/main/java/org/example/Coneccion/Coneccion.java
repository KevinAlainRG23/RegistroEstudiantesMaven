package org.example.Coneccion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Coneccion {

public static Connection getConeccion() throws ClassNotFoundException, SQLException {
    Connection conecion = null;
    var nambeBD = "estudiantes_db";
    var url = "jdbc:mysql://localhost:3306/" + nambeBD;
    var usuario = "root";
    var password = "******";

    Class.forName("com.mysql.cj.jdbc.Driver");
    conecion=DriverManager.getConnection(url,usuario,password);

    return conecion;
}

}
