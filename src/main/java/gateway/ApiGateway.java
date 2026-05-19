/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gateway;

import jakarta.websocket.Session;
import Websocket.ServidorSalud;
import Servidores.ServicioAutorizacion;
import Servidores.ServicioNotificaciones;
import rabbitmq.ProducerEventos;

public class ApiGateway {

    public static void manejarMensaje(String msg, Session session) throws Exception {

        System.out.println("API Gateway recibio:" + msg);

        if (msg.equals("MEDICO")) {
            ServidorSalud.medico = session;
        }

        else if (msg.equals("PACIENTE")) {
            ServidorSalud.paciente = session;
        }

        else if (msg.startsWith("SOLICITAR")) {

            ServicioAutorizacion.procesarSolicitud(msg);
            ServicioNotificaciones.enviarNotificacion("Nueva solicitud");

           ProducerEventos.enviar("Solicitud de acceso");

            if (ServidorSalud.paciente != null) {
                ServidorSalud.paciente.getBasicRemote().sendText("SOLICITAR");
            }
        }

      else if (msg.startsWith("RESPUESTA")) {

    ProducerEventos.enviar("Respuesta del paciente");

    ServicioAutorizacion.guardarRespuesta(msg);

    if (ServidorSalud.medico != null) {
        ServidorSalud.medico.getBasicRemote().sendText(msg);
    }
}
    }
}
