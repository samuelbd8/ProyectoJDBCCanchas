/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author samue
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CanchaDAO {

    
    public boolean guardarCancha(Cancha cancha) {

        String sql =
                "INSERT INTO canchas(nombre, deporte, capacidad) "
                + "VALUES (?, ?, ?)";

        try (
                Connection conn = ConexionDB.conectar();
                PreparedStatement pstmt =
                        conn.prepareStatement(sql)
        ) {

            pstmt.setString(1, cancha.getNombre());
            pstmt.setString(2, cancha.getDeporte());
            pstmt.setInt(3, cancha.getCapacidad());

            int filas = pstmt.executeUpdate();

            return filas > 0;

        } catch (SQLException e) {

            System.out.println("Error al guardar: "
                    + e.getMessage());

            return false;
        }
    }

    
    public void listarCanchas() {

        String sql = "SELECT * FROM canchas";

        try (
                Connection conn = ConexionDB.conectar();
                PreparedStatement pstmt =
                        conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()
        ) {

            System.out.println("\n--- LISTA DE CANCHAS ---");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id")
                        + " | Nombre: " + rs.getString("nombre")
                        + " | Deporte: " + rs.getString("deporte")
                        + " | Capacidad: "
                        + rs.getInt("capacidad")
                );
            }

        } catch (SQLException e) {

            System.out.println("Error al listar: "
                    + e.getMessage());
        }
    }

   
    public boolean actualizarCancha(Cancha cancha) {

        String sql =
                "UPDATE canchas "
                + "SET nombre=?, deporte=?, capacidad=? "
                + "WHERE id=?";

        try (
                Connection conn = ConexionDB.conectar();
                PreparedStatement pstmt =
                        conn.prepareStatement(sql)
        ) {

            pstmt.setString(1, cancha.getNombre());
            pstmt.setString(2, cancha.getDeporte());
            pstmt.setInt(3, cancha.getCapacidad());
            pstmt.setInt(4, cancha.getId());

            int filas = pstmt.executeUpdate();

            return filas > 0;

        } catch (SQLException e) {

            System.out.println("Error al actualizar: "
                    + e.getMessage());

            return false;
        }
    }

    
    public boolean eliminarCancha(int id) {

        String sql =
                "DELETE FROM canchas WHERE id=?";

        try (
                Connection conn = ConexionDB.conectar();
                PreparedStatement pstmt =
                        conn.prepareStatement(sql)
        ) {

            pstmt.setInt(1, id);

            int filas = pstmt.executeUpdate();

            return filas > 0;

        } catch (SQLException e) {

            System.out.println("Error al eliminar: "
                    + e.getMessage());

            return false;
        }
    }
}
