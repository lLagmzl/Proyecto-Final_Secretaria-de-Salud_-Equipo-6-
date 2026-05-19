/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BD;

/**
 *
 * @author LENOVO
 */

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection conectar() {

        try {
           
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

           String url = "jdbc:sqlserver://localhost:1433;databaseName=SaludDB;encrypt=false;trustServerCertificate=true";
            String user = "juan";       
            String password = "333"; 

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Conectado a SQL Server");

            return con;

        } catch (Exception e) {
            System.out.println("Error de conexion a BD");
            e.printStackTrace();
            return null;
        }
    }
}