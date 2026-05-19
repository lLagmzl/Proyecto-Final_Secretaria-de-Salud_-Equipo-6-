/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Websocket;

import java.net.URI;
import jakarta.websocket.*;
import pantallas.FrmSistemaMedico;

@ClientEndpoint
public class ClienteMedico {

    Session session;
    FrmSistemaMedico frame;

    public ClienteMedico(FrmSistemaMedico frame) {
        this.frame = frame;
    }

    public void conectar() {
        try {
            WebSocketContainer container = ContainerProvider.getWebSocketContainer();

            container.connectToServer(
                    this,
                    URI.create("ws://localhost/salud") 
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @OnOpen
    public void abrir(Session session) {
        this.session = session;

        try {
            session.getBasicRemote().sendText("MEDICO");
        } catch (Exception e) {}
        
        //Keepalive para evitar el timeout de NGINX
        new Thread(() -> {
            while (session.isOpen()) {
                try {
                    Thread.sleep(30000); //cada 30 segundos
                    session.getBasicRemote().sendPing(java.nio.ByteBuffer.allocate(0));
                } catch (Exception e) { break; }
            }
        }).start();
    }

    @OnMessage
    public void mensaje(String msg) {

        if (msg.equals("RESPUESTA:SI")) {
            frame.lblEstado.setText("Estado: ACCESO PERMITIDO");
        }

        if (msg.equals("RESPUESTA:NO")) {
            frame.lblEstado.setText("Estado: ACCESO DENEGADO");
        }
    }

    public void solicitar() {
        try {
            session.getBasicRemote().sendText("SOLICITAR");
        } catch (Exception e) {}
    }
}