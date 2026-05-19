/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SolicitudDAO {

  
    public static void guardarSolicitud(
            int idMedico,
            int idPaciente,
            String estado
    ) {

        try {

            Connection con =
                    Conexion.conectar();

            String sql =
            "INSERT INTO solicitudes " +
            "(idMedico,idPaciente,estado,fecha) " +
            "VALUES(?,?,?,GETDATE())";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, idMedico);
            ps.setInt(2, idPaciente);
            ps.setString(3, estado);

            ps.executeUpdate();

            System.out.println(
                    "Solicitud guardada");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    
    public static ResultSet obtenerUltimaSolicitud() {

        try {

            Connection con =
                    Conexion.conectar();

            String sql =
            "SELECT TOP 1 * " +
            "FROM solicitudes " +
            "ORDER BY id DESC";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;
    }

    
    public static void actualizarEstado(
            String estado
    ) {

        try {

            Connection con =
                    Conexion.conectar();

            String sql =
            "UPDATE solicitudes " +
            "SET estado=? " +
            "WHERE id = " +
            "(SELECT MAX(id) FROM solicitudes)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, estado);

            ps.executeUpdate();

            System.out.println(
                    "Estado actualizado");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

   
    public static ResultSet obtenerDatosCompletos() {

        try {

            Connection con =
                    Conexion.conectar();

            String sql =

            "SELECT " +

          

            "m.idMedico, " +
            "m.nombre AS nombreMedico, " +
            "m.cedula, " +
            "m.especialidad, " +
            "m.institucion, " +

           

            "p.idPaciente, " +
            "p.nombre AS nombrePaciente, " +
            "p.fechaNacimiento, " +
            "p.edad, " +
            "p.tipo, " +
            "p.tutor, " +

         

            "c.fecha, " +
            "c.hora, " +

          

            "e.diagnostico, " +
            "e.tratamiento, " +
            "e.ultimaConsulta, " +

            

            "s.estado, " +
            "s.fecha AS fechaSolicitud " +

            "FROM solicitudes s " +

            "INNER JOIN medicos m " +
            "ON s.idMedico = m.idMedico " +

            "INNER JOIN pacientes p " +
            "ON s.idPaciente = p.idPaciente " +

            "INNER JOIN citas c " +
            "ON p.idPaciente = c.idPaciente " +

            "INNER JOIN expedientes e " +
            "ON p.idPaciente = e.idPaciente " +

            "ORDER BY s.id DESC";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;
    }
   public static ResultSet obtenerDatosAutorizacion() {

    ResultSet rs = null;

    try {

        Connection con =
        Conexion.conectar();

        String sql =

        "SELECT " +
        "p.idPaciente, " +
        "p.nombre AS nombrePaciente, " +
        "p.fechaNacimiento, " +
        "p.edad, " +
        "p.tipo, " +
        "p.tutor, " +
        "m.nombre AS nombreMedico, " +
        "m.institucion, " +
        "s.fecha " +

        "FROM solicitudes s " +

        "INNER JOIN pacientes p " +
        "ON s.idPaciente = p.idPaciente " +

        "INNER JOIN medicos m " +
        "ON s.idMedico = m.idMedico " +

        "ORDER BY s.id DESC";

        PreparedStatement ps =
        con.prepareStatement(sql);

        rs = ps.executeQuery();

    } catch(Exception e) {

        e.printStackTrace();

    }

    return rs;
}
   
   public static String obtenerEstadoSolicitud() {

    try {

        Connection con =
        Conexion.conectar();

        String sql =
        "SELECT TOP 1 estado " +
        "FROM solicitudes " +
        "ORDER BY id DESC";

        PreparedStatement ps =
        con.prepareStatement(sql);

        ResultSet rs =
        ps.executeQuery();

        if(rs.next()) {

            return rs.getString("estado");

        }

    } catch(Exception e) {

        e.printStackTrace();

    }

    return "";
}

}