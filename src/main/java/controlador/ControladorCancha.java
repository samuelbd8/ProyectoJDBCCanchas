/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author samue
 */


import modelo.Cancha;
import modelo.CanchaDAO;
import vista.VistaCancha;

public class ControladorCancha {

    private VistaCancha vista;
    private CanchaDAO dao;

    public ControladorCancha(
            VistaCancha vista,
            CanchaDAO dao
    ) {

        this.vista = vista;
        this.dao = dao;
    }

    public void iniciar() {

        int opcion;

        do {

            opcion = vista.mostrarMenu();

            switch (opcion) {

                case 1:

                    registrarCancha();
                    break;

                case 2:

                    dao.listarCanchas();
                    break;

                case 3:

                    actualizarCancha();
                    break;

                case 4:

                    eliminarCancha();
                    break;

                case 5:

                    vista.mostrarMensaje("Saliendo...");
                    break;

                default:

                    vista.mostrarMensaje(
                            "Opción inválida");
            }

        } while (opcion != 5);
    }

    private void registrarCancha() {

        String nombre = vista.pedirNombre();

        String deporte = vista.pedirDeporte();

        int capacidad = vista.pedirCapacidad();

        Cancha cancha =
                new Cancha(nombre, deporte, capacidad);

        boolean exito =
                dao.guardarCancha(cancha);

        if (exito) {

            vista.mostrarMensaje(
                    "Cancha registrada correctamente");

        } else {

            vista.mostrarMensaje(
                    "Error al registrar");
        }
    }

    private void actualizarCancha() {

        int id = vista.pedirId();

        String nombre = vista.pedirNombre();

        String deporte = vista.pedirDeporte();

        int capacidad = vista.pedirCapacidad();

        Cancha cancha =
                new Cancha(
                        id,
                        nombre,
                        deporte,
                        capacidad
                );

        boolean exito =
                dao.actualizarCancha(cancha);

        if (exito) {

            vista.mostrarMensaje(
                    "Cancha actualizada");

        } else {

            vista.mostrarMensaje(
                    "Error al actualizar");
        }
    }

    private void eliminarCancha() {

        int id = vista.pedirId();

        boolean exito =
                dao.eliminarCancha(id);

        if (exito) {

            vista.mostrarMensaje(
                    "Cancha eliminada");

        } else {

            vista.mostrarMensaje(
                    "Error al eliminar");
        }
    }
}
