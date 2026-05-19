/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package security;

/**
 *
 * @author LENOVO
 */

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class KeycloakAuth {

   public static String login(String user, String pass) {

    try {

        URL url = new URL(
            "http://localhost:8180/realms/SaludRealm/protocol/openid-connect/token"
        );

        HttpURLConnection con =
                (HttpURLConnection) url.openConnection();

        con.setRequestMethod("POST");
        con.setDoOutput(true);

        con.setRequestProperty(
                "Content-Type",
                "application/x-www-form-urlencoded"
        );

        String params =
                "client_id=salud-app"
                + "&username=" + user
                + "&password=" + pass
                + "&grant_type=password";

        OutputStream os = con.getOutputStream();

        os.write(params.getBytes());

        os.flush();
        os.close();

        int code = con.getResponseCode();

        System.out.println(code);

        if(code != 200){

            Scanner error =
                    new Scanner(con.getErrorStream());

            while(error.hasNext()) {
                System.out.println(error.nextLine());
            }

            error.close();

            return null;
        }

        Scanner sc =
                new Scanner(con.getInputStream());

        String response = "";

        while(sc.hasNext()) {
            response += sc.nextLine();
        }

        sc.close();

        return response;

    } catch(Exception e) {
        e.printStackTrace();
        return null;
    }
}
}
