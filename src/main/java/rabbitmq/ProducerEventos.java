/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rabbitmq;

/**
 *
 * @author LENOVO
 */


import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;

public class ProducerEventos {

    private final static String QUEUE = "cola_salud";

    public static void enviar(String mensaje) {

        try {

            Connection connection = RabbitConexion.conectar();

            Channel channel = connection.createChannel();

            channel.queueDeclare(QUEUE, false, false, false, null);

            channel.basicPublish(
                    "",
                    QUEUE,
                    null,
                    mensaje.getBytes()
            );

            System.out.println("Evento enviado a RabbitMQ: " + mensaje);

            channel.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}