package Websocket;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */

import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;
import gateway.ApiGateway;

@ServerEndpoint("/salud")
public class ServidorSalud {

    public static Session medico;
    public static Session paciente;

    @OnOpen
    public void abrir(Session session) {
        System.out.println("Cliente conectado: " + session.getId());
    }

    @OnMessage
    public void mensaje(String msg, Session session) throws Exception {
        System.out.println("Mensaje recibido: " + msg);

        ApiGateway.manejarMensaje(msg, session);
    }
}