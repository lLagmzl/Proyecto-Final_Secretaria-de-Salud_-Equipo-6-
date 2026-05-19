/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rabbitmq;

/**
 *
 * @author LENOVO
 */


import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.Connection;

public class RabbitConexion {

    public static Connection conectar() {

        try {

            ConnectionFactory factory = new ConnectionFactory();

            factory.setHost("rabbitmq");
            factory.setUsername("guest");
            factory.setPassword("guest");

            return factory.newConnection();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}