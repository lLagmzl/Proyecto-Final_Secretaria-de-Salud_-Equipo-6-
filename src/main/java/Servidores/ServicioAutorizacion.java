/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servidores;

/**
 *
 * @author LENOVO
 */



import BD.SolicitudDAO;

public class ServicioAutorizacion {

    public static void procesarSolicitud(String msg){

        System.out.println("Procesando solicitud...");

        
        SolicitudDAO.guardarSolicitud(
                1, 
                1, 
                "Pendiente"
        );

    }

    public static void guardarRespuesta(String msg){

        System.out.println("Guardando respuesta...");

        // Actualizar estado
        SolicitudDAO.actualizarEstado(msg);

    }

}