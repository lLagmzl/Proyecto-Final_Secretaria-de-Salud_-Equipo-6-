/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rabbitmq;

/**
 *
 * @author LENOVO
 */


import com.rabbitmq.client.*;

public class ConsumerEventos {

    private final static String QUEUE = "cola_salud";

    public static void consumir() {

        try {

            Connection connection = RabbitConexion.conectar();

            Channel channel = connection.createChannel();

            channel.queueDeclare(QUEUE, false, false, false, null);

            DeliverCallback deliverCallback = (consumerTag, delivery) -> {

                String mensaje = new String(delivery.getBody(), "UTF-8");

                System.out.println("Evento recibido: " + mensaje);
            };

            channel.basicConsume(
                    QUEUE,
                    true,
                    deliverCallback,
                    consumerTag -> {}
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}